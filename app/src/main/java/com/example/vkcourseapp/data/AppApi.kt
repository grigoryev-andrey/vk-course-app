package com.example.vkcourseapp.data

import com.example.vkcourseapp.domain.Category
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

class AppApi {
    suspend fun getAppDetails(): AppDetailsDto {
        delay(2.seconds)
        val app = AppDetailsDto(
            name = "Гильдия Героев: Экшен ММО РПГ",
            developer = "VK Play",
            category = Category.GAME,
            ageRating = 12,
            size = 223.7,
            screenshots = listOf(
                "https://static.rustore.ru/imgproxy/-y8kd-4B6MQ-1OKbAbnoAIMZAzvoMMG9dSiHMpFaTBc/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/dfd33017-e90d-4990-aa8c-6f159d546788.jpg@webp",
                "https://static.rustore.ru/imgproxy/dZCvNtRKKFpzOmGlTxLszUPmwi661IhXynYZGsJQvLw/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/60ec4cbc-dcf6-4e69-aa6f-cc2da7de1af6.jpg@webp",
                "https://static.rustore.ru/imgproxy/g5whSI1uNqaL2TUO7TFfM8M63vXpWXNCm2vlX4Ahvc4/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/c2dde8bc-c4ab-482a-80a5-2789149f598d.jpg@webp",
                "https://static.rustore.ru/imgproxy/TjeurtC7BczOVJt74XhjGYuQnG1l4rx6zpDqyMb00GY/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/08318f76-7a9c-43aa-b4a7-1aa878d00861.jpg@webp",
            ),
            icon = "https://static.rustore.ru/imgproxy/APsbtHxkVa4MZ0DXjnIkSwFQ_KVIcqHK9o3gHY6pvOQ/preset:web_app_icon_62/plain/https://static.rustore.ru/apk/393868735/content/ICON/3f605e3e-f5b3-434c-af4d-77bc5f38820e.png@webp",
            description = "Легендарный рейд героев в Фэнтези РПГ. Станьте героем гильдии и зразите мастера подземелья!"
        )
        return app
    }

    suspend fun getAppsList(): List<AppsItemDto> {
        delay(2.seconds)
        return listOf(
            AppsItemDto(
                "app1", "QuickNote",
                "https://fastly.picsum.photos/id/237/200/200.jpg?hmac=zHUGikXUDyLCCmvyww1izLK3R3k8oRYBRiTizZEdyfI",
                "Удобное приложение для создания заметок.",
                "Продуктивность"
            ),
            AppsItemDto(
                "app2", "Calmalist",
                "https://fastly.picsum.photos/id/238/200/200.jpg?hmac=O4Jc6lqHVfaKVzLf8bWssNTbWzQoaRUC0TDXod9xDdM",
                "Планируйте свои задачи и управляйте делами.",
                "Продуктивность"
            ),
            AppsItemDto(
                "app3", "FitRiver",
                "https://fastly.picsum.photos/id/239/200/200.jpg?hmac=8JqlXUpZ9Xy0H6tMK8sCPQAYU9vUn9Qa8Kg-U9h3sCY",
                "Следите за физической активностью.",
                "Здоровье"
            ),
            AppsItemDto(
                "app4", "TaskLoop",
                "https://fastly.picsum.photos/id/240/200/200.jpg?hmac=PZiJibMUuv5Zpv9MAcqLaCYJOPt-XNuDh3RPBZiGcoY",
                "Организуйте ежедневные задачи.",
                "Продуктивность"
            ),
            AppsItemDto(
                "app5", "Pixtrix",
                "https://fastly.picsum.photos/id/241/200/200.jpg?hmac=F-mDYyK1xUiXjlLd5PvE8EQpTwGfFndV7mMaANDtl28",
                "Редактируйте фотографии и создавайте коллажи.",
                "Фотография"
            ),
            AppsItemDto(
                "app6", "TinyChef",
                "https://fastly.picsum.photos/id/242/200/200.jpg?hmac=Z3aa8zbEQkEMFgnVh0Pn96vmCZHhJ17qzCrePYksrcY",
                "Находите рецепты и готовьте любимые блюда.",
                "Еда"
            ),
            AppsItemDto(
                "app7", "GymMate",
                "https://fastly.picsum.photos/id/243/200/200.jpg?hmac=fW5ZwzzyTBy2t2MROp988oq12mZnKwN0coFLhZEE87s",
                "Тренировки и программы для занятий спортом.",
                "Здоровье"
            ),
            AppsItemDto(
                "app8", "FlowCard",
                "https://fastly.picsum.photos/id/244/200/200.jpg?hmac=Q1gdvE6ZPZUX3nXkxvmzuc12eKVZ9XVEmSH3nCJ2OOo",
                "Удобное управление карточками и информацией.",
                "Инструменты"
            ),
            AppsItemDto(
                "app9", "DreamSafe",
                "https://fastly.picsum.photos/id/2/200/200.jpg?hmac=isSWZUpv7D1D156XcADPOCZlfCG9mmvb8OlXFdvLdK0",
                "Приложение для комфортного отдыха.",
                "Образ жизни"
            ),
            AppsItemDto(
                "app10", "MoodPin",
                "https://fastly.picsum.photos/id/3/200/200.jpg?hmac=N5yYUNYl5gOUcaMmTtnNNtx839TN2qaNM4SaXhQl65U",
                "Отслеживайте настроение каждый день.",
                "Здоровье"
            ),
            AppsItemDto(
                "app11", "Shoply",
                "https://fastly.picsum.photos/id/247/200/200.jpg?hmac=oKt3N5MCdI8hCrzIbokjpVNzUuywbK64CJn1bfRAxbA",
                "Покупайте товары в удобном формате.",
                "Покупки"
            ),
            AppsItemDto(
                "app12", "FeedJoy",
                "https://fastly.picsum.photos/id/248/200/200.jpg?hmac=36BllTJxy_tU762d2RYKfYaSQ3-RmP74hVxabGP_u3o",
                "Читайте интересные новости и публикации.",
                "Новости"
            ),
            AppsItemDto(
                "app13", "Scanwise",
                "https://fastly.picsum.photos/id/249/200/200.jpg?hmac=75zqoHvrxGGVnJnS8h0gUzZ3zniIk6PggG38GjmyOto",
                "Сканируйте документы с помощью смартфона.",
                "Инструменты"
            ),
            AppsItemDto(
                "app14", "MemoSpark",
                "https://fastly.picsum.photos/id/250/200/200.jpg?hmac=23TaEG1txY5qYZ70amm2sUf0GYKo4v7yIbN9ooyqWzs",
                "Сохраняйте идеи и важную информацию.",
                "Продуктивность"
            ),
            AppsItemDto(
                "app15", "ZenRadio",
                "https://fastly.picsum.photos/id/251/200/200.jpg?hmac=_yKttpPQLBisFkKPMRolKUyfZ89QQpENncPdrg8a1J0",
                "Слушайте музыку и расслабляйтесь.",
                "Музыка"
            )
        )
    }
}