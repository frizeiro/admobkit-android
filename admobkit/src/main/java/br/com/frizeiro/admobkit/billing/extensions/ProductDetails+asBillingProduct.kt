package br.com.frizeiro.admobkit.billing.extensions

import br.com.frizeiro.admobkit.billing.BillingProduct
import com.android.billingclient.api.ProductDetails

/**
 * Created by Felipe Frizeiro on 01/09/20.
 */
val ProductDetails.asBillingProduct: BillingProduct
    get() = BillingProduct(this)

val List<ProductDetails>.asBillingProducts: List<BillingProduct>
    get() = map { it.asBillingProduct }
