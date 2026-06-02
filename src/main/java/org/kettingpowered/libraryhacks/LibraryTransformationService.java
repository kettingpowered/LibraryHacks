package org.kettingpowered.libraryhacks;

import cpw.mods.modlauncher.api.*;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;

public class LibraryTransformationService implements ITransformationService {

    static final Logger LOGGER = LoggerFactory.getLogger(LibraryTransformationService.class);

    public @NotNull String name() {
        return "libraryhacks";
    }

    public void initialize(IEnvironment environment) {
        LOGGER.warn("About to do some cursed things...");
    }

    public List<Resource> completeScan(IModuleLayerManager layerManager) {
        layerManager.getLayer(IModuleLayerManager.Layer.PLUGIN)
                .map(ModuleLayer::modules)
                .ifPresent(modules -> {
                    LOGGER.debug("Making PLUGIN modules read libraryhacks");
                    ModuleLayerMigrator.addReads(modules);
                });

        return List.of(new Resource(
                IModuleLayerManager.Layer.GAME,
                Stream.of(
                        ModuleLayerMigrator.moveModule("authlib"),
                        ModuleLayerMigrator.moveModule("brigadier")
                ).filter(Objects::nonNull).toList()
        ));
    }

    public void onLoad(IEnvironment env, Set<String> otherServices) {}

    public @NotNull List<? extends ITransformer<?>> transformers() {
        return List.of();
    }
}
