package br.com.frizeiro.admobkit.billing

import com.android.billingclient.api.ProductDetails

/**
 * Created by Felipe Frizeiro on 31/08/20.
 */
data class BillingProduct(internal val productDetails: ProductDetails) {

    val sku: String
        get() = productDetails.productId

}
