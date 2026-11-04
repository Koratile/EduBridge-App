package intranet.newtownhouse.data.mapper

import intranet.newtownhouse.data.local.entity.MessageEntity
import intranet.newtownhouse.data.model.Message
import intranet.newtownhouse.data.remote.dto.MessageDto
import java.time.Instant

fun MessageEntity.toDomain() = Message(
    id = messageId,
    senderName = senderName,
    subject = subject,
    body = body,
    sentAt = sentAt,
    readAt = readAt
)

fun MessageDto.toEntity() = MessageEntity(
    messageId = messageId,
    senderId = senderId,
    senderName = senderName,
    recipientId = recipientId,
    subject = subject,
    body = body,
    sentAt = runCatching { Instant.parse(sentAt) }.getOrDefault(Instant.now()),
    readAt = readAt?.let { runCatching { Instant.parse(it) }.getOrNull() }
)

fun MessageDto.toDomain() = Message(
    id = messageId,
    senderName = senderName,
    subject = subject,
    body = body,
    sentAt = runCatching { Instant.parse(sentAt) }.getOrDefault(Instant.now()),
    readAt = readAt?.let { runCatching { Instant.parse(it) }.getOrNull() }
)