-if class com.app.pharma_scan.scan.data.remote.MetaData
-keepnames class com.app.pharma_scan.scan.data.remote.MetaData
-if class com.app.pharma_scan.scan.data.remote.MetaData
-keep class com.app.pharma_scan.scan.data.remote.MetaDataJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
