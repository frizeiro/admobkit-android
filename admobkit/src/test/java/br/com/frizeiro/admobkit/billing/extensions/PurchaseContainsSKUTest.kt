package br.com.frizeiro.admobkit.billing.extensions

import br.com.frizeiro.admobkit.billing.BillingPurchase
import com.android.billingclient.api.Purchase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Created by Felipe Frizeiro on 04/12/26.
 */
class PurchaseContainsSKUTest {

    // region Private Variables

    private val purchases = listOf(
        purchase("""{"productIds":["remove_ads","premium"]}"""),
        purchase("""{"productId":"coins"}""")
    )

    // endregion

    // region Public Methods

    @Test
    fun testeSkusReuneOsProdutosDeTodasAsCompras() {
        assertEquals(listOf("remove_ads", "premium", "coins"), purchases.skus())
        assertEquals(listOf("remove_ads", "premium", "coins"), purchases.map { BillingPurchase(it) }.skus())
    }

    @Test
    fun testeContainsEncontraProdutoComprado() {
        assertTrue(purchases.contains("coins"))
        assertTrue(purchases.containsAny(listOf("other", "remove_ads")))
        assertFalse(purchases.contains("other"))

        val billingPurchases = purchases.map { BillingPurchase(it) }
        assertTrue(billingPurchases.contains("premium"))
        assertFalse(billingPurchases.containsAny(listOf("other")))
    }

    // endregion

    // region Private Methods

    private fun purchase(json: String) = Purchase(json, "")

    // endregion

}
