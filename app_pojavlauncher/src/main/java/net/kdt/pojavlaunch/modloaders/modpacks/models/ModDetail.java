package net.kdt.pojavlaunch.modloaders.modpacks.models;

import org.jetbrains.annotations.Nullable;

/**
 * Search filters, passed to APIs
 */
public class SearchFilters {
    public boolean isModpack;
    public String name;
    @Nullable public String mcVersion;
    /** "mod", "resourcepack" ou "shader". Se null, usa mod ou modpack conforme isModpack. */
    @Nullable public String projectType;
    /** "fabric", "forge" ou "neoforge" (minúsculas). Só vale para mods. */
    @Nullable public String loader;
}
