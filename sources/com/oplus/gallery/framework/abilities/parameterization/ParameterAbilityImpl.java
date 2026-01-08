package com.oplus.gallery.framework.abilities.parameterization;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.ase;
import com.oplus.aiunit.vision.bia;
import com.oplus.aiunit.vision.fl;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kse;
import com.oplus.aiunit.vision.oz1;
import com.oplus.aiunit.vision.pse;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.wse;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.xn;
import com.oplus.aiunit.vision.xre;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.yre;
import com.oplus.aiunit.vision.zre;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ParameterAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nParameterAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParameterAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/parameterization/ParameterAbilityImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1#2:165\n1#2:178\n215#3,2:166\n1603#4,9:168\n1855#4:177\n1856#4:179\n1612#4:180\n*S KotlinDebug\n*F\n+ 1 ParameterAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/parameterization/ParameterAbilityImpl\n*L\n118#1:178\n96#1:166,2\n118#1:168,9\n118#1:177\n118#1:179\n118#1:180\n*E\n"})
/* loaded from: classes9.dex */
public final class ParameterAbilityImpl extends fl implements bia {
    public final Context b;
    public final ParameterAbilityImpl c = this;

    /* compiled from: ParameterAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $fileUri;
        final /* synthetic */ boolean $isEditOriginalExist;
        final /* synthetic */ boolean $isOriginalExist;
        final /* synthetic */ pse $pathEntity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Uri uri, pse pse, boolean z, boolean z2) {
            super(0);
            this.$fileUri = uri;
            this.$pathEntity = pse;
            this.$isOriginalExist = z;
            this.$isEditOriginalExist = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "validateExtendDataAndReturn, check exist failed! uri=" + que.b.a(this.$fileUri.toString()) + "origin=" + this.$pathEntity.f() + ", exist=" + this.$isOriginalExist + ", contentEdit=" + this.$pathEntity.a() + ", exist=" + this.$isEditOriginalExist;
        }
    }

    public ParameterAbilityImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.bia
    public final oz1[] K(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "idDataMap");
        kg8.i("ParameterAbilityImpl", new xre(linkedHashMap), 2);
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            ContentValues a2 = xn.a("_data", (String) entry.getValue());
            Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, (long) intValue);
            Intrinsics.checkNotNullExpressionValue(withAppendedId, "withAppendedId(...)");
            pse Y0 = Y0(withAppendedId);
            if (Y0 != null) {
                a2.put("_original_data", Y0.g());
                a2.put("content_edit_data", Y0.b());
                a2.put("origin_res_dir", Y0.d());
                arrayList.add(a2);
            } else {
                a2.put("invalid", (Integer) 1);
                arrayList2.add(a2);
            }
        }
        kg8.i("ParameterAbilityImpl", new yre(arrayList, arrayList2), 2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            wse.f11839a.getClass();
            x2b e = wse.e((ContentValues) it.next());
            if (e != null) {
                arrayList4.add(e);
            }
        }
        kg8.i("ParameterAbilityImpl", new zre(arrayList4), 2);
        wse.f11839a.getClass();
        oz1[] a3 = wse.a(arrayList4);
        kg8.i("ParameterAbilityImpl", new ase(a3), 2);
        return a3;
    }

    /* JADX INFO: finally extract failed */
    public final pse Y0(Uri uri) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(uri, "fileUri");
        kse h6 = h6(uri, OpenFileMode.MODE_READ_AND_WRITE);
        try {
            String obj = StringsKt.trim((CharSequence) h6.a()).toString();
            AutoCloseableKt.closeFinally(h6, null);
            boolean z3 = true;
            if (obj.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.o("ParameterAbilityImpl", "validateExtendDataAndReturn, readEntity failed!", null);
                return null;
            }
            pse pse = (pse) ydb.b(obj, new TypeToken<pse>() { // from class: com.oplus.gallery.framework.abilities.parameterization.ParameterAbilityImpl$validateExtendDataPathEntity$pathEntity$1
            });
            if (pse == null) {
                kg8.o("ParameterAbilityImpl", "validateExtendDataAndReturn, parse json failed!", null);
                return null;
            }
            boolean a2 = tt7.a(pse.f());
            String a3 = pse.a();
            if (a3 == null || a3.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && !tt7.a(pse.a())) {
                z3 = false;
            }
            if (a2 && z3) {
                return new pse(pse.g(), pse.b(), pse.c(), pse.d());
            }
            kg8.u("ParameterAbilityImpl", null, new a(uri, pse, a2, z3), 2);
            return null;
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bia
    public final kse h6(Uri uri, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        kse kse = new kse();
        Context context = this.b;
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        booleanRef.element = fileExtendedContainer.setDataSource(context, uri, openFileMode);
        kg8.i("ParameterOperator", new jse(fileExtendedContainer, booleanRef), 2);
        kse.f6453a = fileExtendedContainer;
        return kse;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.bia
    public final boolean w7(Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "contentUri");
        Intrinsics.checkNotNullParameter(str, "effectName");
        kse h6 = h6(uri, OpenFileMode.MODE_READ_AND_WRITE);
        try {
            String obj = StringsKt.trim((CharSequence) h6.c()).toString();
            AutoCloseableKt.closeFinally(h6, null);
            return StringsKt__StringsKt.contains$default(obj, str, false, 2, (Object) null);
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00a4, code lost:
        if (r2 != null) goto L_0x00b5;
     */
    @Override // com.oplus.aiunit.vision.bia
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.ose z7(android.net.Uri r11) {
        /*
        // Method dump skipped, instructions count: 360
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.parameterization.ParameterAbilityImpl.z7(android.net.Uri):com.oplus.aiunit.vision.ose");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
