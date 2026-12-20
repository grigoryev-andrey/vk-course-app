package com.example.vkcourseapp

data class AppDto(
    val id: String,
    val name: String,
    val iconUrl: String,
    val description: String,
    val category: String
)

object AppsApi {

    fun getSimilarApps(): List<AppDto> = listOf(
        AppDto(
            "app1", "QuickNote",
            "https://fastly.picsum.photos/id/237/200/200.jpg?hmac=zHUGikXUDyLCCmvyww1izLK3R3k8oRYBRiTizZEdyfI",
            "Удобное приложение для создания заметок.",
            "Продуктивность"
        ),
        AppDto(
            "app2", "Calmalist",
            "https://fastly.picsum.photos/id/238/200/200.jpg?hmac=O4Jc6lqHVfaKVzLf8bWssNTbWzQoaRUC0TDXod9xDdM",
            "Планируйте свои задачи и управляйте делами.",
            "Продуктивность"
        ),
        AppDto(
            "app3", "FitRiver",
            "https://fastly.picsum.photos/id/239/200/200.jpg?hmac=8JqlXUpZ9Xy0H6tMK8sCPQAYU9vUn9Qa8Kg-U9h3sCY",
            "Следите за физической активностью.",
            "Здоровье"
        ),
        AppDto(
            "app4", "TaskLoop",
            "https://fastly.picsum.photos/id/240/200/200.jpg?hmac=PZiJibMUuv5Zpv9MAcqLaCYJOPt-XNuDh3RPBZiGcoY",
            "Организуйте ежедневные задачи.",
            "Продуктивность"
        ),
        AppDto(
            "app5", "Pixtrix",
            "https://fastly.picsum.photos/id/241/200/200.jpg?hmac=F-mDYyK1xUiXjlLd5PvE8EQpTwGfFndV7mMaANDtl28",
            "Редактируйте фотографии и создавайте коллажи.",
            "Фотография"
        ),
        AppDto(
            "app6", "TinyChef",
            "https://fastly.picsum.photos/id/242/200/200.jpg?hmac=Z3aa8zbEQkEMFgnVh0Pn96vmCZHhJ17qzCrePYksrcY",
            "Находите рецепты и готовьте любимые блюда.",
            "Еда"
        ),
        AppDto(
            "app7", "GymMate",
            "https://fastly.picsum.photos/id/243/200/200.jpg?hmac=fW5ZwzzyTBy2t2MROp988oq12mZnKwN0coFLhZEE87s",
            "Тренировки и программы для занятий спортом.",
            "Здоровье"
        ),
        AppDto(
            "app8", "FlowCard",
            "https://fastly.picsum.photos/id/244/200/200.jpg?hmac=Q1gdvE6ZPZUX3nXkxvmzuc12eKVZ9XVEmSH3nCJ2OOo",
            "Удобное управление карточками и информацией.",
            "Инструменты"
        ),
        AppDto(
            "app9", "DreamSafe",
            "https://fastly.picsum.photos/id/2/200/200.jpg?hmac=isSWZUpv7D1D156XcADPOCZlfCG9mmvb8OlXFdvLdK0",
            "Приложение для комфортного отдыха.",
            "Образ жизни"
        ),
        AppDto(
            "app10", "MoodPin",
            "https://fastly.picsum.photos/id/3/200/200.jpg?hmac=N5yYUNYl5gOUcaMmTtnNNtx839TN2qaNM4SaXhQl65U",
            "Отслеживайте настроение каждый день.",
            "Здоровье"
        ),
        AppDto(
            "app11", "Shoply",
            "https://fastly.picsum.photos/id/247/200/200.jpg?hmac=oKt3N5MCdI8hCrzIbokjpVNzUuywbK64CJn1bfRAxbA",
            "Покупайте товары в удобном формате.",
            "Покупки"
        ),
        AppDto(
            "app12", "FeedJoy",
            "https://fastly.picsum.photos/id/248/200/200.jpg?hmac=36BllTJxy_tU762d2RYKfYaSQ3-RmP74hVxabGP_u3o",
            "Читайте интересные новости и публикации.",
            "Новости"
        ),
        AppDto(
            "app13", "Scanwise",
            "https://fastly.picsum.photos/id/249/200/200.jpg?hmac=75zqoHvrxGGVnJnS8h0gUzZ3zniIk6PggG38GjmyOto",
            "Сканируйте документы с помощью смартфона.",
            "Инструменты"
        ),
        AppDto(
            "app14", "MemoSpark",
            "https://fastly.picsum.photos/id/250/200/200.jpg?hmac=23TaEG1txY5qYZ70amm2sUf0GYKo4v7yIbN9ooyqWzs",
            "Сохраняйте идеи и важную информацию.",
            "Продуктивность"
        ),
        AppDto(
            "app15", "ZenRadio",
            "https://fastly.picsum.photos/id/251/200/200.jpg?hmac=_yKttpPQLBisFkKPMRolKUyfZ89QQpENncPdrg8a1J0",
            "Слушайте музыку и расслабляйтесь.",
            "Музыка"
        )
    )
}