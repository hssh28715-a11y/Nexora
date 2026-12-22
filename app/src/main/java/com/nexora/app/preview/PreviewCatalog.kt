package com.nexora.app.preview

import androidx.compose.ui.graphics.Color

data class PreviewArtwork(
    val title: String,
    val subtitle: String,
    val colors: List<Color>,
)

data class PreviewPost(
    val id: String,
    val author: String,
    val handle: String,
    val initials: String,
    val caption: String,
    val location: String,
    val appreciationCount: Int,
    val artwork: PreviewArtwork,
)

data class PreviewStory(
    val name: String,
    val initials: String,
    val hasNewStory: Boolean,
)

data class PreviewConversation(
    val id: String,
    val name: String,
    val initials: String,
    val preview: String,
    val time: String,
    val unreadCount: Int,
)

object PreviewCatalog {
    val stories = listOf(
        PreviewStory("Your story", "N", false),
        PreviewStory("Amara", "A", true),
        PreviewStory("Theo", "T", true),
        PreviewStory("Mina", "M", true),
        PreviewStory("Luca", "L", false),
        PreviewStory("Zara", "Z", true),
    )

    val posts = listOf(
        PreviewPost(
            id = "post-aurum",
            author = "Amara Ellis",
            handle = "@amara.ellis",
            initials = "AE",
            caption = "The quiet details are always the ones that stay.",
            location = "Milan, Italy",
            appreciationCount = 284,
            artwork = PreviewArtwork(
                title = "GOLDEN\nHOUR",
                subtitle = "STUDIO Nº 08",
                colors = listOf(Color(0xFF8A5E29), Color(0xFF21180F), Color(0xFF12100D)),
            ),
        ),
        PreviewPost(
            id = "post-form",
            author = "Theo Laurent",
            handle = "@theo.laurent",
            initials = "TL",
            caption = "A study in form, shadow and a little restraint.",
            location = "Paris, France",
            appreciationCount = 192,
            artwork = PreviewArtwork(
                title = "FORM\n& FIELD",
                subtitle = "OBJECTS IN NATURAL LIGHT",
                colors = listOf(Color(0xFF59605A), Color(0xFF252A26), Color(0xFF111312)),
            ),
        ),
        PreviewPost(
            id = "post-tide",
            author = "Mina Okafor",
            handle = "@mina.okafor",
            initials = "MO",
            caption = "Somewhere between the last light and the sea.",
            location = "Lagos, Nigeria",
            appreciationCount = 361,
            artwork = PreviewArtwork(
                title = "AFTER\nTHE TIDE",
                subtitle = "COASTAL JOURNAL",
                colors = listOf(Color(0xFF766148), Color(0xFF24353B), Color(0xFF10181B)),
            ),
        ),
    )

    val explore = listOf(
        PreviewArtwork("Quiet\nspaces", "INTERIORS", listOf(Color(0xFF6D5133), Color(0xFF252018))),
        PreviewArtwork("New\nperspective", "ART & CULTURE", listOf(Color(0xFF5C4F58), Color(0xFF231C25))),
        PreviewArtwork("The\nweekend edit", "TRAVEL", listOf(Color(0xFF526660), Color(0xFF192522))),
        PreviewArtwork("Objects\nwith soul", "DESIGN", listOf(Color(0xFF796A45), Color(0xFF302719))),
        PreviewArtwork("Soft\narchitecture", "PLACES", listOf(Color(0xFF57606C), Color(0xFF1E2228))),
        PreviewArtwork("Made to\nlast", "STYLE", listOf(Color(0xFF6C4E43), Color(0xFF2A1D1A))),
    )

    val reels = listOf(
        PreviewArtwork("A slower\nkind of morning", "VISUAL JOURNAL · 0:18", listOf(Color(0xFF73512C), Color(0xFF17120C))),
        PreviewArtwork("Light finds\nits way in", "STUDIO NOTES · 0:24", listOf(Color(0xFF5C6760), Color(0xFF171C18))),
        PreviewArtwork("Between\nhere and home", "CITY STORIES · 0:31", listOf(Color(0xFF63505C), Color(0xFF1D1720))),
    )

    val conversations = listOf(
        PreviewConversation(
            id = "conversation-amara",
            name = "Amara Ellis",
            initials = "AE",
            preview = "The gallery opens at seven. See you there?",
            time = "10:42",
            unreadCount = 2,
        ),
        PreviewConversation(
            id = "conversation-theo",
            name = "Theo Laurent",
            initials = "TL",
            preview = "That light was unreal.",
            time = "Yesterday",
            unreadCount = 0,
        ),
        PreviewConversation(
            id = "conversation-mina",
            name = "Mina Okafor",
            initials = "MO",
            preview = "Saved you a seat by the window.",
            time = "Mon",
            unreadCount = 1,
        ),
        PreviewConversation(
            id = "conversation-luca",
            name = "Luca Moretti",
            initials = "LM",
            preview = "Sent a note about the new collection.",
            time = "Sun",
            unreadCount = 0,
        ),
    )
}
