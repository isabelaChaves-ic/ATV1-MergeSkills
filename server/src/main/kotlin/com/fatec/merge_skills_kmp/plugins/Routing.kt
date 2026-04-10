package com.fatec.merge_skills_kmp.plugins

import com.fatec.merge_skills_kmp.routes.*
import io.github.jan.supabase.SupabaseClient
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting(supabase: SupabaseClient?) {
    routing {
        get("/api/health") {
            call.respondText("""{"status":"ok"}""", io.ktor.http.ContentType.Application.Json)
        }

        if (supabase != null) {
            userRoutes(supabase)
            courseRoutes(supabase)
            lessonRoutes(supabase)
            questionRoutes(supabase)
            lessonProgressRoutes(supabase)
            questionAttemptRoutes(supabase)
        }
    }
}