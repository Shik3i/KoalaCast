package net.koalastuff.koalacast.buildlogic

import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

/** The `libs` version catalog, usable from inside a convention plugin. */
val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

fun VersionCatalog.int(alias: String): Int = findVersion(alias).get().requiredVersion.toInt()

/** Optional integer version; null when the catalog has no such entry. */
fun VersionCatalog.intOrNull(alias: String): Int? = findVersion(alias).map { it.requiredVersion.toInt() }.orElse(null)
