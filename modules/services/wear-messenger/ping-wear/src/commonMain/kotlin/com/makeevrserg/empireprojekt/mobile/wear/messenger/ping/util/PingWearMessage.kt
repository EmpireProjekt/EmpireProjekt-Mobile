package com.makeevrserg.empireprojekt.mobile.wear.messenger.ping.util

import com.makeevrserg.empireprojekt.mobile.wear.messenger.api.message.model.WearMessage
import kotlinx.serialization.builtins.serializer

val PING_WEAR_MESSAGE: WearMessage<Byte> = WearMessage(path = "/wear/ping", serializer = Byte.serializer())
