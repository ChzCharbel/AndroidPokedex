package com.app.pokedex.data.mapper

fun PokemonDto.toDomain(): Pokemon =
    Pokemon(
        id = id.toString(),
        name = name.replaceFirstChar { it.uppercase() },
        imageUrl = sprites.frontDefault,
        weight = weight,
        height = height,
        types = types.map { it.type.name },
    )
