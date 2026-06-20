-if class com.app.pharma_scan.scan.data.remote.PrescribedMedicine
-keepnames class com.app.pharma_scan.scan.data.remote.PrescribedMedicine
-if class com.app.pharma_scan.scan.data.remote.PrescribedMedicine
-keep class com.app.pharma_scan.scan.data.remote.PrescribedMedicineJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
