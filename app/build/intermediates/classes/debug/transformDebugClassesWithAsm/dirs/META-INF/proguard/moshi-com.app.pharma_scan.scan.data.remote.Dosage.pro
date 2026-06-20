-if class com.app.pharma_scan.scan.data.remote.Dosage
-keepnames class com.app.pharma_scan.scan.data.remote.Dosage
-if class com.app.pharma_scan.scan.data.remote.Dosage
-keep class com.app.pharma_scan.scan.data.remote.DosageJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
