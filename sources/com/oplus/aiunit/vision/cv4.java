package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CopyOliveToExternalDirTask.kt */
@SourceDebugExtension({"SMAP\nCopyOliveToExternalDirTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyOliveToExternalDirTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/olive/CopyOliveToExternalDirTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
/* loaded from: classes10.dex */
public final class cv4 extends jv1 {
    public final String b = "CopyOliveToExternalDirTask";

    /* compiled from: CopyOliveToExternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $realSourceFilePath;
        final /* synthetic */ String $sourceFilePath;
        final /* synthetic */ String $targetFilePath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            super(0);
            this.$sourceFilePath = str;
            this.$realSourceFilePath = str2;
            this.$targetFilePath = str3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("run, sourceFilePath=");
            que que = que.b;
            xr4.c(que, this.$sourceFilePath, sb, ", realSourceFilePath=");
            xr4.c(que, this.$realSourceFilePath, sb, ", targetFilePath=");
            return q62.a(que, this.$targetFilePath, sb);
        }
    }

    /* compiled from: CopyOliveToExternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("run, costTime=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: CopyOliveToExternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<String> $pendingFilePath;
        final /* synthetic */ Ref.ObjectRef<Uri> $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.ObjectRef<String> objectRef, Ref.ObjectRef<Uri> objectRef2) {
            super(0);
            this.$pendingFilePath = objectRef;
            this.$uri = objectRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("run, filePath=");
            que que = que.b;
            xr4.c(que, this.$pendingFilePath.element, sb, ", uri=");
            sb.append(que.a(String.valueOf(this.$uri.element)));
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cv4(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [T, android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0180  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0210  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.aiunit.vision.jv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
        // Method dump skipped, instructions count: 537
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cv4.a():void");
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
