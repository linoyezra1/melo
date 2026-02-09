package com.melo.app.data

import com.melo.app.data.model.Route
import com.melo.app.data.model.Stop

object MockData {
    val routes = listOf(
        Route(
            id = "default-1",
            title = "יום כיף עם ילדים בגיל 1-2",
            description = "מסלול כיף יום אחד מתאים לילדים בגיל 1-2, כולל פעילויות חוץ ובילוי לכל המשפחה. כל המסלול כולל תשלום: שייק + מכונות משחקים. אוכל שהבאתם מהבית – חופשי. מסלול מתאים להורים עם תינוקות.",
            categories = listOf("עם ילדים", "משפחתי"),
            duration = "3-4 שעות",
            area = "תל אביב",
            isFree = false,
            strollerFriendly = true,
            coverImageUrl = "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?w=800",
            stops = listOf(
                Stop(
                    id = "default-1-1",
                    name = "אגם הסופרלנד",
                    description = "נקודת התחלה - חניה נוחה ופיקניק לפני תחילת המסלול",
                    tip = "הביאי איתך אוכל מהבית - חופשי",
                    lat = 32.1100,
                    lng = 34.8000,
                    imageUrl = "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?w=600",
                    navigationLink = "https://www.google.com/maps/search/?api=1&query=32.1100,34.8000"
                ),
                Stop(
                    id = "default-1-2",
                    name = "גינת משחקים לאורך השביל",
                    description = "גיל מתאים 1-2, לשחק ולהתנסות. גינת משחקים בטוחה עם מתקנים מתאימים לגיל הרך",
                    tip = "מומלץ להביא מים ונעליים נוחות",
                    lat = 32.1120,
                    lng = 34.8020,
                    imageUrl = "https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=600",
                    navigationLink = "https://www.google.com/maps/search/?api=1&query=32.1120,34.8020"
                ),
                Stop(
                    id = "default-1-3",
                    name = "ברבזים וחתולים לאורך השביל",
                    description = "חיות אפשר לראות בדרך - חוויה מרגשת לילדים קטנים",
                    tip = "שמרי על שקט כדי לא להפחיד את החיות",
                    lat = 32.1140,
                    lng = 34.8040,
                    imageUrl = "https://images.unsplash.com/photo-1518791841217-8f162f1e1131?w=600",
                    navigationLink = "https://www.google.com/maps/search/?api=1&query=32.1140,34.8040"
                ),
                Stop(
                    id = "default-1-4",
                    name = "YSP Planet / BFRSH",
                    description = "מכונות לילדים, כורסאות מסאז', שייקים (BFRSH). מקום מושלם למנוחה והנאה. תמונה של העסק זמינה",
                    tip = "הזמיני מראש - המקום מאוד מבוקש בסופי שבוע",
                    lat = 32.1160,
                    lng = 34.8060,
                    imageUrl = "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=600",
                    navigationLink = "https://www.google.com/maps/search/?api=1&query=32.1160,34.8060",
                    instagramLink = "https://instagram.com/yspplanet"
                ),
                Stop(
                    id = "default-1-5",
                    name = "חזרה אל האוטו",
                    description = "סיום המסלול - חזרה לנקודת ההתחלה",
                    tip = "וודאי שהכל נאסף ושהכל בסדר לפני היציאה",
                    lat = 32.1100,
                    lng = 34.8000,
                    imageUrl = "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?w=600",
                    navigationLink = "https://www.google.com/maps/search/?api=1&query=32.1100,34.8000"
                )
            ),
            likesCount = 0,
            createdByUser = false
        ),
        Route(
            id = "1",
            title = "ערב יין עם חברות",
            description = "ערב מושלם של יין, שיחה וצחוקים. בואי לגלות את המקומות הכי טובים לשתות יין בעיר.",
            categories = listOf("ערב עם חברים", "בבית"),
            duration = "3-4 שעות",
            area = "תל אביב",
            isFree = false,
            strollerFriendly = false,
            coverImageUrl = "https://images.unsplash.com/photo-1510812431401-41d2bd2722f3?w=800",
            stops = listOf(
                Stop(
                    id = "1-1",
                    name = "ביסטרו יין",
                    description = "מקום קסום עם מבחר יינות מהעולם. מומלץ לקחת את הטעימה של 5 יינות.",
                    tip = "בקשי מהמלצר המלצה אישית לפי הטעם שלך",
                    lat = 32.0853,
                    lng = 34.7818,
                    imageUrl = "https://images.unsplash.com/photo-1510812431401-41d2bd2722f3?w=600",
                    navigationLink = "https://www.google.com/maps/search/?api=1&query=32.0853,34.7818",
                    instagramLink = null
                ),
                Stop(
                    id = "1-2",
                    name = "מסעדת רוזה",
                    description = "מסעדה אינטימית עם אווירה חמה. המנות מושלמות ליין.",
                    tip = "הזמיני מראש - המקום מאוד מבוקש",
                    lat = 32.0860,
                    lng = 34.7825,
                    imageUrl = "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=600"
                ),
                Stop(
                    id = "1-3",
                    name = "בר קוקטיילים",
                    description = "סיום מושלם עם קוקטיילים מעוצבים ואווירה קלילה.",
                    lat = 32.0845,
                    lng = 34.7800,
                    imageUrl = "https://images.unsplash.com/photo-1514362545857-3bc16c4c7d1b?w=600"
                )
            )
        ),
        Route(
            id = "2",
            title = "שבת משפחתית קלילה",
            description = "יום שבת מושלם עם הילדים. פעילויות מהנות לכל המשפחה.",
            categories = listOf("עם ילדים", "טבע"),
            duration = "5-6 שעות",
            area = "ירושלים",
            isFree = true,
            strollerFriendly = true,
            coverImageUrl = "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?w=800",
            stops = listOf(
                Stop(
                    id = "2-1",
                    name = "פארק הירקון",
                    description = "פארק גדול עם מגרשי משחקים, אגם ופינות ישיבה מוצלות.",
                    tip = "הביאי איתך כריך ופירות לפיקניק",
                    lat = 32.1100,
                    lng = 34.8000,
                    imageUrl = "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?w=600"
                ),
                Stop(
                    id = "2-2",
                    name = "מוזיאון המדע",
                    description = "מוזיאון אינטראקטיבי שמעורר סקרנות וצחוקים. מושלם לילדים.",
                    lat = 32.1120,
                    lng = 34.8020,
                    imageUrl = "https://images.unsplash.com/photo-1582719471384-894fbb16e074?w=600"
                ),
                Stop(
                    id = "2-3",
                    name = "גלידרייה מקומית",
                    description = "גלידה ביתית עם טעמים מיוחדים. הילדים יאהבו!",
                    lat = 32.1080,
                    lng = 34.7980,
                    imageUrl = "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=600"
                )
            )
        ),
        Route(
            id = "3",
            title = "דייט שקיעה וקפה",
            description = "דייט רומנטי מושלם שמתחיל בשקיעה ומסתיים עם קפה חם.",
            categories = listOf("זוגי", "ספונטני"),
            duration = "2-3 שעות",
            area = "חיפה",
            isFree = true,
            strollerFriendly = false,
            coverImageUrl = "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=800",
            stops = listOf(
                Stop(
                    id = "3-1",
                    name = "נקודת תצפית",
                    description = "מקום קסום לצפייה בשקיעה. הביאי שמיכה ונשנושים.",
                    tip = "הגיעי 30 דקות לפני השקיעה לתפוס מקום טוב",
                    lat = 32.8200,
                    lng = 34.9800,
                    imageUrl = "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=600"
                ),
                Stop(
                    id = "3-2",
                    name = "קפה בוטיק",
                    description = "קפה קטן ואינטימי עם עוגות ביתיות. אווירה רומנטית מושלמת.",
                    lat = 32.8180,
                    lng = 34.9820,
                    imageUrl = "https://images.unsplash.com/photo-1501339847302-ac426a4a7cbb?w=600"
                )
            )
        ),
        Route(
            id = "4",
            title = "יום טבע עם עגלת קפה",
            description = "טיול רגלי קליל בטבע עם עצירות לקפה. מושלם עם עגלה.",
            categories = listOf("טבע", "עם ילדים", "ספונטני"),
            duration = "4-5 שעות",
            area = "הגליל",
            isFree = true,
            strollerFriendly = true,
            coverImageUrl = "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=800",
            stops = listOf(
                Stop(
                    id = "4-1",
                    name = "שביל הטבע",
                    description = "שביל נוח וקליל המתאים לעגלות. נוף ירוק ושליו.",
                    tip = "הביאי מים ונעליים נוחות",
                    lat = 33.0000,
                    lng = 35.3000,
                    imageUrl = "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=600"
                ),
                Stop(
                    id = "4-2",
                    name = "קפה בטבע",
                    description = "בית קפה קטן מוקף בטבע. קפה מעולה ונוף מדהים.",
                    lat = 33.0020,
                    lng = 35.3020,
                    imageUrl = "https://images.unsplash.com/photo-1501339847302-ac426a4a7cbb?w=600"
                ),
                Stop(
                    id = "4-3",
                    name = "נקודת תצפית",
                    description = "תצפית פנורמית על הנוף. מקום מושלם לתמונות.",
                    lat = 33.0010,
                    lng = 35.3010,
                    imageUrl = "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=600"
                )
            )
        ),
        Route(
            id = "5",
            title = "ערב ביתי מושלם",
            description = "כל מה שצריך לערב מושלם בבית. מתכונים, משחקים ואווירה חמה.",
            categories = listOf("בבית", "ערב עם חברים"),
            duration = "4-5 שעות",
            area = "כל מקום",
            isFree = true,
            strollerFriendly = true,
            coverImageUrl = "https://images.unsplash.com/photo-1556912172-45b7abe8b7e1?w=800",
            stops = listOf(
                Stop(
                    id = "5-1",
                    name = "הכנת ארוחה משותפת",
                    description = "בחרי מתכון פשוט וטעים. בישול ביחד זה הכי כיף!",
                    tip = "הכיני מראש את רשימת הקניות",
                    lat = 0.0,
                    lng = 0.0,
                    imageUrl = "https://images.unsplash.com/photo-1556912172-45b7abe8b7e1?w=600"
                ),
                Stop(
                    id = "5-2",
                    name = "משחקי לוח",
                    description = "ערב משחקים עם חברים. בחרי משחקים שכולם אוהבים.",
                    lat = 0.0,
                    lng = 0.0,
                    imageUrl = "https://images.unsplash.com/photo-1606166186600-53e3c1c4743e?w=600"
                ),
                Stop(
                    id = "5-3",
                    name = "קינוחים וקפה",
                    description = "סיום מתוק עם קינוח ביתי וקפה טוב.",
                    lat = 0.0,
                    lng = 0.0,
                    imageUrl = "https://images.unsplash.com/photo-1501339847302-ac426a4a7cbb?w=600"
                )
            )
        ),
        Route(
            id = "default-2",
            title = "שבת משפחתית קלילה",
            description = "יום שבת מושלם עם הילדים. פעילויות מהנות לכל המשפחה בטבע ובמקומות פתוחים.",
            categories = listOf("עם ילדים", "טבע", "משפחתי"),
            duration = "5-6 שעות",
            area = "ירושלים",
            isFree = true,
            strollerFriendly = true,
            coverImageUrl = "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?w=800",
            stops = listOf(
                Stop(
                    id = "default-2-1",
                    name = "פארק הירקון",
                    description = "פארק גדול עם מגרשי משחקים, אגם ופינות ישיבה מוצלות. מושלם לפיקניק משפחתי",
                    tip = "הביאי איתך כריך ופירות לפיקניק",
                    lat = 32.1100,
                    lng = 34.8000,
                    imageUrl = "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?w=600",
                    navigationLink = "https://www.google.com/maps/search/?api=1&query=32.1100,34.8000"
                ),
                Stop(
                    id = "default-2-2",
                    name = "מוזיאון המדע",
                    description = "מוזיאון אינטראקטיבי שמעורר סקרנות וצחוקים. מושלם לילדים בגילאים שונים",
                    tip = "הזמיני כרטיסים מראש בסופי שבוע",
                    lat = 32.1120,
                    lng = 34.8020,
                    imageUrl = "https://images.unsplash.com/photo-1582719471384-894fbb16e074?w=600",
                    navigationLink = "https://www.google.com/maps/search/?api=1&query=32.1120,34.8020"
                ),
                Stop(
                    id = "default-2-3",
                    name = "גלידרייה מקומית",
                    description = "גלידה ביתית עם טעמים מיוחדים. הילדים יאהבו!",
                    tip = "נסי את הטעם המיוחד של המקום",
                    lat = 32.1080,
                    lng = 34.7980,
                    imageUrl = "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=600",
                    navigationLink = "https://www.google.com/maps/search/?api=1&query=32.1080,34.7980"
                )
            ),
            likesCount = 0,
            createdByUser = false
        )
    )

    val categories = listOf(
        "ערב עם חברים",
        "זוגי",
        "עם ילדים",
        "ספונטני",
        "טבע",
        "בבית"
    )
}

