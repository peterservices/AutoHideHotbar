stonecutter active "26.4.1-fabric"

// See https://stonecutter.kikugie.dev/wiki/config/params
stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    // Makes version- and loader-specific properties apply from `stoncutter.properties.toml`
    properties {
        tags(version, loader)
    }

    // Adds constants to Stonecutter comments (i.e. for `//? if fabric {...`)
    constants {
        match(loader, "fabric", "neoforge")
    }

    swaps["mod_version"] = "\"${properties["mod.version"]}\";"
    swaps["minecraft"] = "\"${current.version}\";"
    constants["release"] = properties["mod.id"] != "template"
    targets["fapi"] = properties.getOrNull("deps.fabric_api") ?: "0"

    replacements {
        // Stonecutter won't let you chain or override replacements >:( so we only
        // apply this replacement on 26.3 to allow the 26.2 replacement to apply
        string(current.parsed <= "26.3" && current.parsed >= "26.3") {
            replace("net.minecraft.client.gui.GuiPipeline", "com.mojang.renderpearl.api.pipeline.RenderPipeline")
            replace("Lnet/minecraft/client/gui/GuiPipeline", "Lcom/mojang/renderpearl/api/pipeline/RenderPipeline")
        }

        string(current.parsed <= "26.3") {
            replace("RenderHudLayerEvent", "RenderGuiLayerEvent")
            replace("VanillaHudLayers", "VanillaGuiLayers")
            replace("GuiPipeline", "RenderPipeline")

            replace("(GuiGraphicsExtractor graphics, CallbackInfo ci)", "(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci)")
            replace("(ctx)", "(ctx, tick)")
        }

        string(current.parsed <= "26.2") {
            replace("net.minecraft.client.gui.GuiPipeline", "com.mojang.blaze3d.pipeline.RenderPipeline")
            replace("Lnet/minecraft/client/gui/GuiPipeline", "Lcom/mojang/blaze3d/pipeline/RenderPipeline")
        }

        string (current.parsed <= "26.1.2", "renderer_classes_26_1") {
            replace("ContextualBar", "ContextualBarRenderer")
            replace("ExperienceBar", "ExperienceBarRenderer")
            replace("Hud;", "Gui;") // Prevent partial matches against classes starting with Gui
            replace("Hud.class", "Gui.class")
            replace("JumpableVehicleBar", "JumpableVehicleBarRenderer")
            replace("LocatorBar", "LocatorBarRenderer")
        }

        string(current.parsed <= "26.1.2") {
            replace("Minecraft.getInstance().gui.screen()", "Minecraft.getInstance().screen")
        }
    }
}
