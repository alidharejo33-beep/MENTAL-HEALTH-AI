package com.example.data.model

data class VideoResource(
    val id: String,
    val title: String,
    val channel: String,
    val category: String, // e.g., "Anxiety", "Depression", "ADHD", "Sleep", "Mindfulness"
    val duration: String,
    val views: String,
    val publishedDate: String,
    val description: String,
    val youtubeUrl: String,
    val thumbnailUrl: String
)

data class LibraryArticle(
    val id: String,
    val title: String,
    val category: String, // "Anxiety", "Depression", "Stress", "Relationships", "Self-Esteem", "Sleep", "ADHD", "Mindfulness", "Productivity", "Emotional Wellness"
    val readTime: String,
    val author: String,
    val summary: String,
    val keyTakeaways: List<String>,
    val fullContent: String,
    val actionItems: List<String>
)

data class Affirmation(
    val id: Int,
    val text: String,
    val category: String
)

object CuratedMentalHealthContent {
    val AFFIRMATIONS = listOf(
        Affirmation(1, "You don't have to solve everything today. One gentle step is enough.", "Patience"),
        Affirmation(2, "Small steps still move you forward, no matter how quiet.", "Progress"),
        Affirmation(3, "Rest is productive. Your body and mind deserve time to heal.", "Self-Care"),
        Affirmation(4, "Your feelings are valid, understandable, and allowed to exist.", "Validation"),
        Affirmation(5, "You are stronger than the temporary storm inside your mind.", "Strength"),
        Affirmation(6, "Breathe in peace, release the pressure to be perfect.", "Mindfulness"),
        Affirmation(7, "You belong here, and your presence matters deeply.", "Self-Worth"),
        Affirmation(8, "It is safe for you to slow down and let go of stress.", "Peace")
    )

    val FEATURED_VIDEOS = listOf(
        VideoResource(
            id = "v1",
            title = "How to Process Your Emotions & Reduce Anxiety",
            channel = "Therapy in a Nutshell",
            category = "Anxiety",
            duration = "12:45",
            views = "1.2M",
            publishedDate = "2 months ago",
            description = "Learn evidence-based somatic and cognitive techniques to safely feel, process, and release anxiety.",
            youtubeUrl = "https://www.youtube.com/watch?v=l7TONauJGfc",
            thumbnailUrl = "https://img.youtube.com/vi/l7TONauJGfc/hqdefault.jpg"
        ),
        VideoResource(
            id = "v2",
            title = "Understanding Depression & Rebuilding Energy",
            channel = "Psych Hub",
            category = "Depression",
            duration = "08:30",
            views = "850K",
            publishedDate = "4 months ago",
            description = "A compassionate breakdown of clinical depression, neurochemistry, and daily micro-habits for recovery.",
            youtubeUrl = "https://www.youtube.com/watch?v=z-IR48Mb3W0",
            thumbnailUrl = "https://img.youtube.com/vi/z-IR48Mb3W0/hqdefault.jpg"
        ),
        VideoResource(
            id = "v3",
            title = "How ADHD Brains Work & Strategies That Help",
            channel = "HealthyGamerGG",
            category = "ADHD",
            duration = "22:15",
            views = "2.4M",
            publishedDate = "1 month ago",
            description = "Psychiatrist Dr. Alok Kanojia explains executive dysfunction, dopamine regulation, and practical focus systems.",
            youtubeUrl = "https://www.youtube.com/watch?v=JowPKYCky4w",
            thumbnailUrl = "https://img.youtube.com/vi/JowPKYCky4w/hqdefault.jpg"
        ),
        VideoResource(
            id = "v4",
            title = "Overcoming Panic Attacks: Grounding in 60 Seconds",
            channel = "MedCircle",
            category = "Panic Attacks",
            duration = "10:10",
            views = "980K",
            publishedDate = "3 months ago",
            description = "Dr. Ramani Durvasula shares physical grounding exercises to deactivate the nervous system during panic.",
            youtubeUrl = "https://www.youtube.com/watch?v=8I5q0LAnKio",
            thumbnailUrl = "https://img.youtube.com/vi/8I5q0LAnKio/hqdefault.jpg"
        ),
        VideoResource(
            id = "v5",
            title = "The Science of Better Sleep & Nervous System Reset",
            channel = "Mayo Clinic",
            category = "Sleep",
            duration = "14:20",
            views = "1.5M",
            publishedDate = "5 months ago",
            description = "Mayo Clinic sleep experts explain circadian rhythm alignment, evening wind-down protocols, and insomnia management.",
            youtubeUrl = "https://www.youtube.com/watch?v=132X-_aG6aU",
            thumbnailUrl = "https://img.youtube.com/vi/132X-_aG6aU/hqdefault.jpg"
        ),
        VideoResource(
            id = "v6",
            title = "Emotional Intelligence: Managing Stressful Relationships",
            channel = "TED Health",
            category = "Relationships",
            duration = "16:05",
            views = "3.1M",
            publishedDate = "6 months ago",
            description = "Insights on boundary setting, active listening, and protecting your mental peace in complex social dynamics.",
            youtubeUrl = "https://www.youtube.com/watch?v=Y7m9eNoB3NU",
            thumbnailUrl = "https://img.youtube.com/vi/Y7m9eNoB3NU/hqdefault.jpg"
        )
    )

    val LIBRARY_ARTICLES = listOf(
        LibraryArticle(
            id = "art_1",
            title = "Navigating Acute Anxiety: Evidence-Based Grounding Tools",
            category = "Anxiety",
            readTime = "4 min read",
            author = "Dr. Sarah Lin, MD (Psychiatry)",
            summary = "Understand the physiological fight-or-flight trigger and practice 3 rapid grounding tools recommended by psychiatrists.",
            keyTakeaways = listOf(
                "Anxiety is a physical alarm system, not a personal flaw.",
                "Diaphragmatic breathing lowers heart rate within 90 seconds.",
                "The 5-4-3-2-1 sensory technique brings focus back to the present moment."
            ),
            fullContent = """
                Anxiety often arrives as a sudden surge of adrenaline, creating racing thoughts, tightness in the chest, or a sense of dread.
                
                Psychiatrists emphasize that anxiety is an overactive nervous system response. When your brain senses threat (even emotional or imagined threat), it activates the sympathetic nervous system.
                
                To reset this cycle:
                1. Box Breathing: Inhale for 4 seconds, hold for 4, exhale for 4, hold for 4. Repeat 4 times.
                2. 5-4-3-2-1 Sensory Grounding: Identify 5 things you see, 4 you can touch, 3 you hear, 2 you smell, 1 you taste.
                3. Cognitive Reframing: Remind yourself, "I am uncomfortable right now, but I am safe. This wave will pass."
            """.trimIndent(),
            actionItems = listOf(
                "Try the 4-7-8 breathing circle in the Wellness tab.",
                "Name 3 physical objects around you to ground your focus."
            )
        ),
        LibraryArticle(
            id = "art_2",
            title = "Understanding Depression: Gentle Steps to Rebuild Motivation",
            category = "Depression",
            readTime = "5 min read",
            author = "Dr. Marcus Vance, PsyD",
            summary = "Explore behavioral activation principles to break the cycle of low energy and isolate manageable micro-goals.",
            keyTakeaways = listOf(
                "Action precedes motivation—waiting to 'feel like it' keeps you stuck.",
                "Micro-steps (e.g., opening a window) count as real progress.",
                "Self-compassion accelerates healing faster than self-criticism."
            ),
            fullContent = """
                Depression creates a heavy fog that makes even simple tasks feel monumental. This leads to withdrawal, which paradoxically deepens feeling isolated and fatigued.
                
                Psychological research highlights Behavioral Activation: breaking tasks into the smallest possible unit.
                
                If washing dishes feels impossible, wash just one cup. If taking a walk feels exhausting, stand by the door for 30 seconds. Each micro-action signals to your neural circuits that agency is returning.
            """.trimIndent(),
            actionItems = listOf(
                "Pick one 2-minute goal for today.",
                "Log your current mood in the MindCare tracker."
            )
        ),
        LibraryArticle(
            id = "art_3",
            title = "Sleep Hygiene & Circadian Alignment for Restful Nights",
            category = "Sleep",
            readTime = "4 min read",
            author = "Cleveland Clinic Sleep Medicine",
            summary = "Learn how light exposure, temperature, and mental wind-down routines affect melatonin production and REM sleep.",
            keyTakeaways = listOf(
                "Morning sunlight sets your night sleep clock.",
                "Blue light suppresses melatonin for up to 2 hours.",
                "Keep your bedroom cool (around 65°F - 68°F / 18°C - 20°C)."
            ),
            fullContent = """
                Quality sleep is fundamental to emotional regulation and cognitive clarity. Chronic sleep disruption exacerbates anxiety and mood swings.
                
                To optimize sleep architecture:
                - Dim overhead lights 1 hour before bed.
                - Practice non-sleep deep rest (NSDR) or progressive muscle relaxation.
                - Reserve the bed exclusively for sleep and rest.
            """.trimIndent(),
            actionItems = listOf(
                "Set a consistent bed time alarm.",
                "Try night wind-down breathing before sleep."
            )
        ),
        LibraryArticle(
            id = "art_4",
            title = "ADHD & Executive Dysfunction: Building Frictionless Routines",
            category = "ADHD",
            readTime = "6 min read",
            author = "Dr. Elena Rostova, MD",
            summary = "Discover externalized memory tools, body doubling, and dopamine-friendly task structuring for neurodivergent minds.",
            keyTakeaways = listOf(
                "Executive dysfunction is a working memory deficit, not laziness.",
                "Visual checklists reduce cognitive load dramatically.",
                "Time-blocking with built-in buffer time prevents burnout."
            ),
            fullContent = """
                Living with ADHD means your brain's dopamine reward pathways regulate attention differently. Standard advice ("just focus") often fails.
                
                Instead of relying on sheer willpower, design external cues:
                - Use visual timers (like countdown rings).
                - Work in short 15-minute bursts followed by movement.
                - Group similar tasks together to avoid frequent context switching.
            """.trimIndent(),
            actionItems = listOf(
                "Break your current task into 3 sub-steps.",
                "Set a 15-minute gentle focus timer."
            )
        )
    )
}
