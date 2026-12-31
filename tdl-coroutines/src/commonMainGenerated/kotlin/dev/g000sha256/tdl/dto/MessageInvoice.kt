/*
 * Copyright 2025-2026 Georgii Ippolitov (g000sha256)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.g000sha256.tdl.dto

import kotlin.Any
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * A message with an invoice from a bot. Use getInternalLink with internalLinkTypeBotStart to share the invoice.
 *
 * @property productInfo Information about the product.
 * @property currency Currency for the product price.
 * @property totalAmount Product total price in the smallest units of the currency.
 * @property startParameter Unique invoice bot startParameter to be passed to getInternalLink.
 * @property isTest True, if the invoice is a test invoice.
 * @property needShippingAddress True, if the shipping address must be specified.
 * @property receiptMessageId The identifier of the message with the receipt, after the product has been purchased.
 * @property paidMedia Extended media attached to the invoice; may be null if none.
 * @property paidMediaCaption Extended media caption; may be null if none.
 */
public class MessageInvoice public constructor(
    public val productInfo: ProductInfo,
    public val currency: String,
    public val totalAmount: Long,
    public val startParameter: String,
    public val isTest: Boolean,
    public val needShippingAddress: Boolean,
    public val receiptMessageId: Long,
    public val paidMedia: PaidMedia? = null,
    public val paidMediaCaption: FormattedText? = null,
) : MessageContent() {
    override fun equals(other: Any?): Boolean {
        if (other === this) {
            return true
        }
        if (other == null) {
            return false
        }
        if (other::class != this::class) {
            return false
        }
        other as MessageInvoice
        if (other.productInfo != productInfo) {
            return false
        }
        if (other.currency != currency) {
            return false
        }
        if (other.totalAmount != totalAmount) {
            return false
        }
        if (other.startParameter != startParameter) {
            return false
        }
        if (other.isTest != isTest) {
            return false
        }
        if (other.needShippingAddress != needShippingAddress) {
            return false
        }
        if (other.receiptMessageId != receiptMessageId) {
            return false
        }
        if (other.paidMedia != paidMedia) {
            return false
        }
        return other.paidMediaCaption == paidMediaCaption
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + productInfo.hashCode()
        hashCode = 31 * hashCode + currency.hashCode()
        hashCode = 31 * hashCode + totalAmount.hashCode()
        hashCode = 31 * hashCode + startParameter.hashCode()
        hashCode = 31 * hashCode + isTest.hashCode()
        hashCode = 31 * hashCode + needShippingAddress.hashCode()
        hashCode = 31 * hashCode + receiptMessageId.hashCode()
        hashCode = 31 * hashCode + paidMedia.hashCode()
        hashCode = 31 * hashCode + paidMediaCaption.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageInvoice")
            append("(")
            append("productInfo=")
            append(productInfo)
            append(", ")
            append("currency=")
            append(currency)
            append(", ")
            append("totalAmount=")
            append(totalAmount)
            append(", ")
            append("startParameter=")
            append(startParameter)
            append(", ")
            append("isTest=")
            append(isTest)
            append(", ")
            append("needShippingAddress=")
            append(needShippingAddress)
            append(", ")
            append("receiptMessageId=")
            append(receiptMessageId)
            append(", ")
            append("paidMedia=")
            append(paidMedia)
            append(", ")
            append("paidMediaCaption=")
            append(paidMediaCaption)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        productInfo: ProductInfo = this.productInfo,
        currency: String = this.currency,
        totalAmount: Long = this.totalAmount,
        startParameter: String = this.startParameter,
        isTest: Boolean = this.isTest,
        needShippingAddress: Boolean = this.needShippingAddress,
        receiptMessageId: Long = this.receiptMessageId,
        paidMedia: PaidMedia? = this.paidMedia,
        paidMediaCaption: FormattedText? = this.paidMediaCaption,
    ): MessageInvoice {
        return MessageInvoice(
            productInfo = productInfo,
            currency = currency,
            totalAmount = totalAmount,
            startParameter = startParameter,
            isTest = isTest,
            needShippingAddress = needShippingAddress,
            receiptMessageId = receiptMessageId,
            paidMedia = paidMedia,
            paidMediaCaption = paidMediaCaption,
        )
    }
}
