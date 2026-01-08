package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.photoeditor.editingvvm.output.ContentEditFileProcessType;
import com.oplus.gallery.photoeditor.editingvvm.output.OriginFileProcessType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SaveEditInfoDbTask.kt */
@SourceDebugExtension({"SMAP\nSaveEditInfoDbTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveEditInfoDbTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/parametric/SaveEditInfoDbTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n"})
/* loaded from: classes10.dex */
public final class paj extends jv1 {
    public final String b = "SaveEditInfoDbTask";

    /* compiled from: SaveEditInfoDbTask.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8407a;

        static {
            int[] iArr = new int[ContentEditFileProcessType.values().length];
            try {
                iArr[ContentEditFileProcessType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentEditFileProcessType.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContentEditFileProcessType.CLEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8407a = iArr;
        }
    }

    /* compiled from: SaveEditInfoDbTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ lse $newParametricDataEntity;
        final /* synthetic */ lse $oldParametricDataEntity;
        final /* synthetic */ ContentValues $originContentValues;
        final /* synthetic */ OriginFileProcessType $originalFileProcessType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(OriginFileProcessType originFileProcessType, lse lse, lse lse2, ContentValues contentValues) {
            super(0);
            this.$originalFileProcessType = originFileProcessType;
            this.$oldParametricDataEntity = lse;
            this.$newParametricDataEntity = lse2;
            this.$originContentValues = contentValues;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("run, originalFileProcessType=");
            sb.append(this.$originalFileProcessType);
            sb.append(", oldParametricDataEntity=");
            sb.append(this.$oldParametricDataEntity);
            sb.append(", newParametricDataEntity=");
            lse lse = this.$newParametricDataEntity;
            String l = hma.l(lse.b);
            String l2 = hma.l(this.$newParametricDataEntity.c);
            String str = lse.f6900a;
            int i = lse.d;
            String str2 = lse.e;
            lse.getClass();
            sb.append(new lse(i, str, l, l2, str2));
            sb.append(", originContentValues=");
            ContentValues contentValues = new ContentValues(this.$originContentValues);
            contentValues.put("latitude", Double.valueOf(Double.NaN));
            contentValues.putNull("data");
            contentValues.put("longitude", Double.valueOf(Double.NaN));
            sb.append(contentValues);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public paj(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    public static ContentValues c(String str, String str2, String str3, String str4, boolean z) {
        boolean z2;
        ContentValues a2 = xn.a("_data", str);
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            a2.put("_original_data", str2);
        }
        if (z) {
            a2.put("content_edit_data", str3);
        }
        a2.put("invalid", (Integer) 0);
        a2.put("origin_res_dir", str4);
        return a2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00d0  */
    @Override // com.oplus.aiunit.vision.jv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
        // Method dump skipped, instructions count: 381
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.paj.a():void");
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
