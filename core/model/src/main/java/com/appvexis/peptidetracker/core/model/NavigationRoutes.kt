package com.appvexis.peptidetracker.core.model

import kotlinx.serialization.Serializable

/**
 * Type-safe navigation route for the Dashboard screen.
 */
@Serializable
object DashboardRoute

/**
 * Type-safe navigation route for the Protocols screen.
 */
@Serializable
object ProtocolsRoute

/**
 * Type-safe navigation route for the Insights/Reports screen.
 */
@Serializable
object InsightsRoute

/**
 * Type-safe navigation route for the More/Settings screen.
 */
@Serializable
object MoreRoute

/**
 * Type-safe navigation route for the Onboarding screen.
 */
@Serializable
object OnboardingRoute

/**
 * Type-safe navigation route for the Peptide Encyclopedia list screen.
 */
@Serializable
object EncyclopediaRoute

/**
 * Type-safe navigation route for the Peptide Detail screen.
 */
@Serializable
data class PeptideDetailRoute(val peptideId: String)

/**
 * Type-safe navigation route for the Reconstitution Calculator screen.
 */
@Serializable
object CalculatorRoute

// Protocol Routes
@Serializable
data class ProtocolDetailRoute(val protocolId: String)

@Serializable
object CreateProtocolRoute

@Serializable
data class AddCompoundRoute(val protocolId: String)

// Dose Logging Routes
@Serializable
object DailyLogRoute

@Serializable
object DoseHistoryRoute



