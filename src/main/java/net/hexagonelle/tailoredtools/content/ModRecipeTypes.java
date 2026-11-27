package net.hexagonelle.tailoredtools.content;


import static net.hexagonelle.tailoredtools.content.registers.RecipeTypeRegistry.*;
import static net.hexagonelle.tailoredtools.content.suppliers.RecipeTypeSuppliers.*;

public class ModRecipeTypes {
    public static void init() {

        registerRecipeType("crafting_repair", () -> createRecipeType("crafting_repair"));

    }
}
