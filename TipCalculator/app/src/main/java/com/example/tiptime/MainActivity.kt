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

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.runtime.MutableState
import androidx.compose.ui.text.input.ImeAction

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
    val tip = calculateTip(amount)
    //var tipInput: MutableState<String> = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .statusBarsPadding()
            .padding(horizontal = 40.dp)
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.calculate_tip),
            modifier = Modifier
                .padding(bottom = 16.dp, top = 40.dp)
                .align(alignment = Alignment.Start)
        )
        EditNumberField( label = R.string.bill_amount, // label resource ID
                         value = amountInput, // emitt hoisztolok!
                         onValueChange = { amountInput = it }, // meg tobb hoisztolasi!
                         modifier = Modifier.padding(32.dp).fillMaxWidth() )
        Text(
            text = stringResource(R.string.tip_amount, tip),
            style = MaterialTheme.typography.displaySmall
        )
        Spacer(modifier = Modifier.height(150.dp))
    }
}

@Composable
fun EditNumberField(
    @StringRes label: Int,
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
                // itt teszi bele a %s sablonba a tipet, azt meg a labelbe
               label = { Text( stringResource(R.string.bill_amount) ) },
               // Android NumPad a teljes billentyuzet helyett
               keyboardOptions = KeyboardOptions.Default.copy(
                                    keyboardType = KeyboardType.Number,
                                    imeAction = ImeAction.Done // pipa gomb az Android billentyuzeten
               ),
               singleLine = true,
               modifier = modifier
    )
}

/**
 * Calculates the tip based on the user input and format the tip amount
 * according to the local currency.
 * Example would be "$10.00" or "3 500 Ft".
 */
private fun calculateTip(amount: Double, tipPercent: Double = 15.0): String {
    val tip: Double = tipPercent / 100 * amount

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