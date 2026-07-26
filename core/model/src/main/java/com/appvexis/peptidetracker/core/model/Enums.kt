package com.appvexis.peptidetracker.core.model

/**
 * Lifecycle status of a peptide cycle stack.
 */
enum class ProtocolStatus {
    ACTIVE,
    PAUSED,
    COMPLETED,
    ARCHIVED
}

/**
 * Injection/administration frequency modes.
 */
enum class FrequencyType {
    DAILY,
    WEEKLY,
    CUSTOM,  // E.g., Specific days of week [Monday, Thursday]
    CYCLE    // E.g., "5 days on, 2 days off"
}

/**
 * Dosing metrics supported.
 */
enum class DoseUnit {
    MG,
    MCG,
    IU
}

/**
 * Mode of peptide delivery.
 */
enum class AdminRoute {
    SUBQ,
    IM,
    INTRANASAL,
    ORAL,
    TOPICAL
}

/**
 * Logging status of a scheduled dose.
 */
enum class DoseStatus {
    PENDING,
    TAKEN,
    MISSED,
    SKIPPED
}

/**
 * State of local tissue recovery at an injection site.
 */
enum class HealingStatus {
    OK,
    BRUISED,
    LUMP,
    REDNESS
}

/**
 * Lifecycle status of a peptide vial in user stock.
 */
enum class InventoryStatus {
    IN_STOCK,
    IN_USE,
    EXPIRED,
    EMPTY
}
