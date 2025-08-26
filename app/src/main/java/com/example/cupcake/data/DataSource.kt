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
package com.example.cupcake.data

import com.example.cupcake.R

object DataSource {
    val flavors = listOf(
        R.string.vanilla,
        R.string.chocolate,
        R.string.red_velvet,
        R.string.salted_caramel,
        R.string.coffee
    )

    val quantityOptions = listOf(
        Pair(R.string.one_cupcake, 1),          //Actually it's written as: Pair(R.string.one_cupcake, 1)
        Pair(R.string.six_cupcakes, 6),         //R.string.one_cupcake is actually just an integer number under the hood.
        Pair(R.string.twelve_cupcakes, 12)
    )
}

/*
When you create a string in res/values/strings.xml like:

<string name="one_cupcake">1 cupcake</string>

The Android build system automatically generates a unique integer ID for it in the R class.

So in code:

R.string.one_cupcake   // maybe equals 2131624035 (just an example int)

It looks like R.string.one_cupcake, but that’s just a human-readable label. At runtime, it’s really just an integer key.*/
