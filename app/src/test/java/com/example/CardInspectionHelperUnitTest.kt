package com.example

import com.example.model.CardCatalog
import com.example.model.UnitOnBoard
import com.example.ui.components.CardInspectionHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class CardInspectionHelperUnitTest {

    @Test
    fun `fromBoardUnit does not emit damage taken modifier row for damaged unit`() {
        val bear = CardCatalog.getCard("card_badgerbear")
        val damagedUnit = UnitOnBoard(
            instanceId = "u_bear",
            template = bear,
            ownerIsPlayer = true,
            power = 4,
            health = 2,
            maxHealth = 4,
            keywords = emptySet()
        )

        val model = CardInspectionHelper.fromBoardUnit(
            unit = damagedUnit,
            combat = null
        )

        assertEquals(2, model.effectiveHealth)
        assertEquals(4, model.maxHealth)
        assertFalse(model.modifiers.any { it.title == "Sát thương đã nhận" })
    }
}
