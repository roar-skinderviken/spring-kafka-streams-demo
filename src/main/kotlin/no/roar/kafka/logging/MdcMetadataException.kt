package no.roar.kafka.logging

class MdcMetadataException(
    override val message: String,
) : Exception(message)
