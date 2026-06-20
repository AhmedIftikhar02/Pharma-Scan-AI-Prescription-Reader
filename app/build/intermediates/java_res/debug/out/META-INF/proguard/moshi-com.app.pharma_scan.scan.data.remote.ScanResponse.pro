-if class com.app.pharma_scan.scan.data.remote.ScanResponse
-keepnames class com.app.pharma_scan.scan.data.remote.ScanResponse
-if class com.app.pharma_scan.scan.data.remote.ScanResponse
-keep class com.app.pharma_scan.scan.data.remote.ScanResponseJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
