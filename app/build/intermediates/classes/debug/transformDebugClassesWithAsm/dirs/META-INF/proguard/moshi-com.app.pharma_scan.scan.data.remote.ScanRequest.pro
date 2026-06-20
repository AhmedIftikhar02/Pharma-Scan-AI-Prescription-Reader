-if class com.app.pharma_scan.scan.data.remote.ScanRequest
-keepnames class com.app.pharma_scan.scan.data.remote.ScanRequest
-if class com.app.pharma_scan.scan.data.remote.ScanRequest
-keep class com.app.pharma_scan.scan.data.remote.ScanRequestJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
