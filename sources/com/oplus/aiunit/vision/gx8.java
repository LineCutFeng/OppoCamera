package com.oplus.aiunit.vision;

import android.location.Address;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GeocoderExt.kt */
/* loaded from: classes8.dex */
public final class gx8 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isGcj02Location;
    final /* synthetic */ Ref.DoubleRef $lat;
    final /* synthetic */ Ref.DoubleRef $lng;
    final /* synthetic */ Address $location;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gx8(boolean z, Address address, Ref.DoubleRef doubleRef, Ref.DoubleRef doubleRef2) {
        super(0);
        this.$isGcj02Location = z;
        this.$location = address;
        this.$lat = doubleRef;
        this.$lng = doubleRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str;
        StringBuilder sb = new StringBuilder("compatGetFromLocation, isGcj02Location = ");
        sb.append(this.$isGcj02Location);
        sb.append(", location: ");
        Address address = this.$location;
        if (address == null || (str = address.toString()) == null) {
            str = "";
        }
        sb.append(ow8.a(str));
        sb.append(", latitude = ");
        sb.append(ow8.a(String.valueOf(this.$lat.element)));
        sb.append(", longitude = ");
        sb.append(ow8.a(String.valueOf(this.$lng.element)));
        return sb.toString();
    }
}
