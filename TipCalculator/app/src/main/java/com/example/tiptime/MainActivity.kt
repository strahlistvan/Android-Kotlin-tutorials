/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.tiptime

import android.graphics.drawable.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tiptime.ui.theme.TipTimeTheme
import java.text.NumberFormat
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import java.text.DecimalFormat
import java.util.Locale
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Switch
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.material3.Icon

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            TipTimeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    TipTimeLayout()
                }
            }
        }
    }
}

@Composable
fun TipTimeLayout() {

    // Idehoisztoltam
    var amountInput: String by remember { mutableStateOf("") }
    val amount: Double = amountInput.toDoubleOrNull() ?: 0.0

    var percentInput: String by remember { mutableStateOf("") }
    val percent: Double = percentInput.toDoubleOrNull() ?: 0.0

    var roundUp: Boolean by remember { mutableStateOf(false) }


    val tip = calculateTip(amount = amount, tipPercent = percent,  roundUp = roundUp)

    Column(
        modifier = Modifier
            .statusBarsPadding()
            .padding(horizontal = 40.dp)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState()), // telefon forgatasanak kezelese
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.calculate_tip),
            modifier = Modifier
                .padding(bottom = 16.dp, top = 40.dp)
                .align(alignment = Alignment.Start)
        )
        EditNumberField(
            label = R.string.bill_amount, // label resource ID
            leadingIcon = R.drawable.money,
            value = amountInput, // emitt hoisztolok!
            onValueChange = { amountInput = it }, // meg tobb hoisztolasi!
            modifier = Modifier.padding(bottom =24.dp).fillMaxWidth()
        )
        EditNumberField(
            label = R.string.how_was_the_service, // label resource ID
            leadingIcon = R.drawable.percent,
            value = percentInput,
            onValueChange = { percentInput = it },
            modifier = Modifier.padding(bottom = 32.dp).fillMaxWidth()
        )
        Text(
            text = stringResource(R.string.tip_amount, tip),
            style = MaterialTheme.typography.displaySmall
        )
        Spacer(modifier = Modifier.height(150.dp))
        RoundTheTipRow(
            roundUp = roundUp, // remember MutableState
            onRoundUpChange = { roundUp = it },
            modifier = Modifier.padding(24.dp)
        )
    }
}

@Composable
fun EditNumberField(
    @StringRes label: Int,
    @DrawableRes leadingIcon: Int,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
      // Hoisztolva ide: TipTimeLayout
     // var amountInput: MutableState<String> = mutableStateOf("0")
    // var amountInput: MutableState<String> = remember { mutableStateOf("0") }
   //  var amountInput : String by remember { mutableStateOf("0") }
  //   val amount: Double = amountInput.toDoubleOrNull() ?: 0.0
    //   val tip = calculateTip(amount, tipPercent = 16.66)

    TextField( value = value, // hoisztolt value egyenesen bele a TextField.value-ba
               onValueChange = onValueChange, // { amountInput = it }, // hoisztolandusz!
               leadingIcon = { Icon(painter = painterResource(id = leadingIcon), contentDescription = null) },
                // itt teszi bele a %s sablonba a tipet, azt meg a labelbe
               label = { Text( stringResource(label) ) },
               // Android NumPad a teljes billentyuzet helyett
               keyboardOptions = KeyboardOptions.Default.copy(
                                    keyboardType = KeyboardType.Number,
                                    imeAction = ImeAction.Done // pipa gomb az Android billentyuzeten
               ),
               singleLine = true,
               modifier = modifier
    )
}

@Composable
fun RoundTheTipRow(
    modifier: Modifier = Modifier
   ,roundUp: Boolean
   ,onRoundUpChange: (Boolean) -> Unit,
){
    Row( modifier = modifier
        .fillMaxWidth()
        .size(48.dp)
        ,verticalAlignment = Alignment.CenterVertically
    ){
     Text(stringResource(R.string.round_tip_up))
     Switch( checked = roundUp // parameterbol hoisztolva
            ,onCheckedChange = onRoundUpChange // parameterbol hoisztolva
            ,modifier = modifier.fillMaxWidth().wrapContentWidth(Alignment.End)
     )
    }
}

/**
 * Calculates the tip based on the user input and format the tip amount
 * according to the local currency.
 * Example would be "$10.00" or "3 500 Ft".
 */
private fun calculateTip(amount: Double, tipPercent: Double = 15.0, roundUp: Boolean = false): String {
    var tip: Double = tipPercent / 100 * amount
    if (roundUp) {
        tip = 100 * kotlin.math.ceil(tip / 100)
    }

    val hunLocale = Locale("hu", "HU")
    val currencyFormatter: DecimalFormat = NumberFormat.getCurrencyInstance(hunLocale) as DecimalFormat
    currencyFormatter.maximumFractionDigits = 0 // nem kell tizedesjegy
    currencyFormatter.decimalFormatSymbols.groupingSeparator = ' '
    currencyFormatter.decimalFormatSymbols.decimalSeparator = ','
    currencyFormatter.isGroupingUsed = true // ezres csoportok

    return currencyFormatter.format(tip) // forintositasilag!
}

@Preview(showBackground = true)
@Composable
fun TipTimeLayoutPreview() {
    TipTimeTheme {
        TipTimeLayout()
    }
}