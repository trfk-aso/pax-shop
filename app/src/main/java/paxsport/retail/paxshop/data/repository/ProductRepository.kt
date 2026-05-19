package paxsport.retail.paxshop.data.repository

import paxsport.retail.paxshop.data.model.Product
import paxsport.retail.paxshop.data.model.ProductCategory

object ProductRepository {

    val products = listOf(
        Product(
            id = 1,
            name = "Carbon Road Bike",
            description = "Lightweight carbon frame road bicycle with 21-speed Shimano gearing. Perfect for long rides and competitive cycling.",
            price = 899.99,
            category = ProductCategory.BICYCLES,
            imageUrl = "https://images.unsplash.com/photo-1485965120184-e220f721d03e?w=800"
        ),
        Product(
            id = 2,
            name = "Pro Fishing Rod Set",
            description = "2-piece graphite fishing rod with heavy-duty reel combo. 7ft length, suitable for freshwater and saltwater fishing.",
            price = 129.99,
            category = ProductCategory.FISHING_GEAR,
            imageUrl = "https://eumer.fi/pictures/847050_07402a6.jpg"
        ),
        Product(
            id = 3,
            name = "4-Season Camping Tent",
            description = "Dome-style 4-person tent with double-layer waterproof rainfly. Withstands winds up to 50mph. Easy 15-minute setup.",
            price = 249.99,
            category = ProductCategory.CAMPING,
            imageUrl = "https://www.naturehike.com/cdn/shop/files/Lgloo3CampingTent1.jpg?v=1740108996&width=1080"
        ),
        Product(
            id = 4,
            name = "Inflatable Kayak",
            description = "2-person inflatable kayak with aluminum paddles and hand pump. High-pressure drop-stitch floor for rigidity.",
            price = 399.99,
            category = ProductCategory.BOATS,
            imageUrl = "https://lodka5.com.ua/image/cache/catalog/easyphoto/20591/kayak-jobe-gama-365-atlantic-green-all-roundtouring-600025002-photo-14-jpg-2-900x900watermark.webp"
        ),
        Product(
            id = 5,
            name = "Sport Backpack 45L",
            description = "Hydration-compatible 45L hiking backpack with multiple compartments, rain cover, and ergonomic hip belt.",
            price = 89.99,
            category = ProductCategory.SPORTS_GOODS,
            imageUrl = "https://www.fischersports.com/media/1536x2048/b1/15/06/1726236293/z05324_waterproof_backpack_45l_01.png"
        ),
        Product(
            id = 6,
            name = "Mountain Bike Helmet",
            description = "MIPS-certified mountain bike helmet with 18 ventilation channels and adjustable fit dial. CE EN1078 approved.",
            price = 74.99,
            category = ProductCategory.BICYCLES,
            imageUrl = "https://outdoormaster.com/cdn/shop/files/01--emerald_green-rhino_full_face_bike_helmets.jpg?v=1740035671&width=1200"
        ),
        Product(
            id = 7,
            name = "Fishing Tackle Box Set",
            description = "Complete 320-piece fishing tackle set with lures, hooks, sinkers, swivels, and bobbers in a waterproof tackle box.",
            price = 44.99,
            category = ProductCategory.FISHING_GEAR,
            imageUrl = "https://stonetackle.com/cdn/shop/articles/Stone_Tackle-21_Large_b3e51b21-e616-4424-92f0-f1b4fca6ae6d.jpg?v=1704315982"
        ),
        Product(
            id = 8,
            name = "Camping Sleeping Bag",
            description = "3-season mummy sleeping bag rated to -5°C. Lightweight 1.2kg with compression sack. Recycled fill insulation.",
            price = 79.99,
            category = ProductCategory.CAMPING,
            imageUrl = "https://www.kingcamp.com/cdn/shop/products/KingcampDuckDownSleepingBag_2_5d09e6e6-388b-4335-8250-8462618a505e.jpg?v=1691341108&width=1600"
        ),
        Product(
            id = 9,
            name = "Aluminium Rowing Boat",
            description = "14ft aluminium flat-bottom row boat. Capacity 3 persons / 340kg. Corrosion-resistant, maintenance-free hull.",
            price = 1199.99,
            category = ProductCategory.BOATS,
            imageUrl = "https://shop.chastheboat.co.uk/cdn/shop/products/12ft_semiflat_angle_bow_2_2048x.jpg?v=1582974783"
        ),
        Product(
            id = 10,
            name = "Trail Running Shoes",
            description = "Grippy trail running shoes with waterproof Gore-Tex membrane, Vibram outsole and cushioned midsole.",
            price = 134.99,
            category = ProductCategory.SPORTS_GOODS,
            imageUrl = "https://contents.mediadecathlon.com/p2622804/k\$107b8341be6f3b263c18ea8b72891d5b/women-s-trail-running-shoe-tr2-black-pink-blue.jpg"
        )
    )

    fun getById(id: Int): Product? = products.find { it.id == id }
    fun getByCategory(category: ProductCategory): List<Product> = products.filter { it.category == category }

    fun observeAll(): kotlinx.coroutines.flow.Flow<List<Product>> = kotlinx.coroutines.flow.flowOf(products)
    fun observeById(id: Int): kotlinx.coroutines.flow.Flow<Product?> = kotlinx.coroutines.flow.flowOf(getById(id))
}
