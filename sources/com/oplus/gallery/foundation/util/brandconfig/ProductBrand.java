package com.oplus.gallery.foundation.util.brandconfig;

import com.customer.feedback.sdk.model.RequestData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ProductBrand.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/util/brandconfig/ProductBrand;", "", RequestData.TYPE_BRAND, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "REALME_BRAND", "OPPO_BRAND", "ONEPLUS_BRAND", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ProductBrand extends Enum<ProductBrand> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProductBrand[] $VALUES;
    private final String brand;
    public static final ProductBrand REALME_BRAND = new ProductBrand("REALME_BRAND", 0, "realme");
    public static final ProductBrand OPPO_BRAND = new ProductBrand("OPPO_BRAND", 1, "OPPO");
    public static final ProductBrand ONEPLUS_BRAND = new ProductBrand("ONEPLUS_BRAND", 2, "OnePlus");

    private static final /* synthetic */ ProductBrand[] $values() {
        return new ProductBrand[]{REALME_BRAND, OPPO_BRAND, ONEPLUS_BRAND};
    }

    static {
        ProductBrand[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ProductBrand(String str, int i, String str2) {
        this.brand = str2;
    }

    public static EnumEntries<ProductBrand> getEntries() {
        return $ENTRIES;
    }

    public static ProductBrand valueOf(String str) {
        return (ProductBrand) Enum.valueOf(ProductBrand.class, str);
    }

    public static ProductBrand[] values() {
        return (ProductBrand[]) $VALUES.clone();
    }

    public final String getBrand() {
        return this.brand;
    }
}
