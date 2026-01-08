package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigStrategy.kt */
/* loaded from: classes9.dex */
public final class yq4 {

    /* renamed from: a  reason: collision with root package name */
    public static final a f12669a = new a();

    /* compiled from: ConfigStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a implements n7a {
        @Override // com.oplus.aiunit.vision.n7a
        public final StorageQuality a(zu2 zu2) {
            StorageQuality storageQuality;
            StorageQuality storageQuality2;
            StorageQuality storageQuality3;
            Intrinsics.checkNotNullParameter(zu2, "options");
            StorageQuality storageQuality4 = zu2.c;
            int i = zu2.f13138a;
            if (storageQuality4 == StorageQuality.LOSSLESS || storageQuality4 == (storageQuality = StorageQuality.HIGH_QUALITY) || storageQuality4 == (storageQuality2 = StorageQuality.MIDDLE_QUALITY) || storageQuality4 == (storageQuality3 = StorageQuality.LOW_QUALITY)) {
                return storageQuality4;
            }
            if (m6m.j(i) || m6m.l(i)) {
                return storageQuality3;
            }
            if (m6m.i(i)) {
                return storageQuality2;
            }
            return storageQuality;
        }
    }
}
