-if class com.app.pharma_scan.scan.data.remote.Frequency
-keepnames class com.app.pharma_scan.scan.data.remote.Frequency
-if class com.app.pharma_scan.scan.data.remote.Frequency
-keep class com.app.pharma_scan.scan.data.remote.FrequencyJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
