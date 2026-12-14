plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName.set("demo_assets")
    dynamicDelivery {
        deliveryType.set("on-demand")
    }
}
