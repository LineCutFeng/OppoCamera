package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.studyalbum.client.StudyAlbumClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StudyRecognizeApi.kt */
@SourceDebugExtension({"SMAP\nStudyRecognizeApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudyRecognizeApi.kt\ncom/oplus/gallery/foundation/ai/study/StudyRecognizeApi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1855#2,2:146\n1549#2:148\n1620#2,3:149\n1549#2:152\n1620#2,3:153\n1#3:156\n*S KotlinDebug\n*F\n+ 1 StudyRecognizeApi.kt\ncom/oplus/gallery/foundation/ai/study/StudyRecognizeApi\n*L\n75#1:146,2\n110#1:148\n110#1:149,3\n111#1:152\n111#1:153,3\n*E\n"})
/* loaded from: classes9.dex */
public final class sfl {

    /* renamed from: a  reason: collision with root package name */
    public StudyAlbumClient f9910a;
    public final String b;

    /* compiled from: StudyRecognizeApi.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ sfl $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sfl sfl) {
            super(0);
            this.$this_runCatching = sfl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "current runs StudyAlbumClient version is: " + this.$this_runCatching.b;
        }
    }

    /* compiled from: StudyRecognizeApi.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "studyAlbumClient init failed: " + this.$it;
        }
    }

    /* compiled from: StudyRecognizeApi.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class c extends Enum<c> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        private final int value;
        public static final c UP = new c("UP", 0, 1);
        public static final c LEFT = new c("LEFT", 1, 2);
        public static final c DOWN = new c("DOWN", 2, 4);
        public static final c RIGHT = new c("RIGHT", 3, 8);
        public static final c UNKNOWN = new c("UNKNOWN", 4, 15);

        private static final /* synthetic */ c[] $values() {
            return new c[]{UP, LEFT, DOWN, RIGHT, UNKNOWN};
        }

        static {
            c[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private c(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    public sfl(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "";
        try {
            Result.Companion companion = Result.Companion;
            StudyAlbumClient studyAlbumClient = new StudyAlbumClient(context, "study_album");
            this.f9910a = studyAlbumClient;
            this.b = String.valueOf(studyAlbumClient.getPluginVersion());
            kg8.c("StudyRecognizeApi", 3, new a(this));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.s("StudyRecognizeApi", 3, null, new b(r4), 4);
        }
    }
}
