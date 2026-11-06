package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.MessageEntity
import intranet.newtonhouse.data.remote.dto.MessageDto
import intranet.newtonhouse.data.remote.model.Message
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