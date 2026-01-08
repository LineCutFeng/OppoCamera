package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.ArrayMap;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import com.oplus.gallery.photoeditor.editingvvm.output.OriginFileProcessType;
import com.oplus.gallery.photoeditor.editingvvm.output.SaveType;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OliveVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyOliveExportImage$1$3", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class j5e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ w3e $bean;
    int label;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function4<Bitmap, Bitmap, Object, Integer, Unit> {
        final /* synthetic */ w3e $bean;
        final /* synthetic */ h this$0;

        /* compiled from: OliveVM.kt */
        /* renamed from: com.oplus.aiunit.vision.j5e$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0264a extends Lambda implements Function3<Bitmap, Bitmap, Object, Unit> {
            final /* synthetic */ Integer $resultCode;
            final /* synthetic */ h this$0;

            /* compiled from: OliveVM.kt */
            @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyOliveExportImage$1$3$1$1$1$1", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.j5e$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0265a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Bitmap $bitmap;
                final /* synthetic */ Bitmap $gainBitmap;
                final /* synthetic */ Object $metadataInfo;
                final /* synthetic */ Integer $resultCode;
                int label;
                final /* synthetic */ h this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0265a(h hVar, Bitmap bitmap, Bitmap bitmap2, Object obj, Integer num, Continuation<? super C0265a> continuation) {
                    super(2, continuation);
                    this.this$0 = hVar;
                    this.$bitmap = bitmap;
                    this.$gainBitmap = bitmap2;
                    this.$metadataInfo = obj;
                    this.$resultCode = num;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0265a(this.this$0, this.$bitmap, this.$gainBitmap, this.$metadataInfo, this.$resultCode, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    UltraHdrInfo ultraHdrInfo;
                    UHdrMetadataPack uHdrMetadataPack;
                    b65 b65;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        h hVar = this.this$0;
                        Bitmap bitmap = this.$bitmap;
                        Bitmap bitmap2 = this.$gainBitmap;
                        Object obj2 = this.$metadataInfo;
                        Integer num = this.$resultCode;
                        List<String> list = h.Q;
                        hVar.getClass();
                        laj laj = null;
                        if (obj2 instanceof UltraHdrInfo) {
                            ultraHdrInfo = (UltraHdrInfo) obj2;
                        } else {
                            ultraHdrInfo = null;
                        }
                        if (ultraHdrInfo != null) {
                            uHdrMetadataPack = new UHdrMetadataPack(ultraHdrInfo);
                        } else {
                            uHdrMetadataPack = null;
                        }
                        if (bitmap == null) {
                            hVar.J(null, null, null, 4);
                        } else {
                            xpa xpa = hVar.c;
                            if (xpa == null || (b65 = (b65) han.b(xpa, "InputArgumentsVM/DataSource")) == null) {
                                kg8.H("OliveVM", 3, g4e.INSTANCE);
                                hVar.J(null, null, null, 4);
                            } else {
                                ArrayMap arrayMap = new ArrayMap();
                                arrayMap.put("KEY_DATA_SOURCE", b65);
                                arrayMap.put("KEY_EFFECT_BITMAP", bitmap);
                                Object t = hVar.f9810a.b.t(MetadataType.EXTENDED, "color.space");
                                Intrinsics.checkNotNull(t, "null cannot be cast to non-null type android.graphics.ColorSpace");
                                arrayMap.put("KEY_COLOR_SPACE", (ColorSpace) t);
                                arrayMap.put("KEY_CONTEXT", hVar.d);
                                if (!(bitmap2 == null || uHdrMetadataPack == null)) {
                                    arrayMap.put("KEY_HDR_IMAGE_CONTENT", new up9(bitmap2, uHdrMetadataPack));
                                }
                                arrayMap.put("KEY_SAVE_TYPE", SaveType.NORMAL);
                                arrayMap.put("KEY_ORIGIN_FILE_PROCESS_TYPE", OriginFileProcessType.NONE);
                                arrayMap.put("KEY_OLIVE_VIDEO_ENGINE", (mpa) hVar.o.getValue());
                                kg8.c("OliveVM", 3, new f4e(arrayMap));
                                laj = new laj(arrayMap);
                            }
                        }
                        if (laj == null) {
                            hVar.I(false);
                        } else {
                            Job unused = BuildersKt__Builders_commonKt.launch$default(hVar, Dispatchers.getIO(), null, new y5e(laj, hVar, bitmap, num, null), 2, null);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0265a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0264a(h hVar, Integer num) {
                super(3);
                this.this$0 = hVar;
                this.$resultCode = num;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Bitmap bitmap2, Object obj) {
                invoke(bitmap, bitmap2, obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap, Bitmap bitmap2, Object obj) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getMain(), null, new C0265a(this.this$0, bitmap, bitmap2, obj, this.$resultCode, null), 2, null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, w3e w3e) {
            super(4);
            this.this$0 = hVar;
            this.$bean = w3e;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Bitmap bitmap2, Object obj, Integer num) {
            invoke(bitmap, bitmap2, obj, num);
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x0068 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v6, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r13v9, types: [java.util.ArrayList] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(android.graphics.Bitmap r10, android.graphics.Bitmap r11, java.lang.Object r12, java.lang.Integer r13) {
            /*
                r9 = this;
                if (r10 != 0) goto L_0x000b
                com.oplus.gallery.photoeditor.editingvvm.olive.h r9 = r9.this$0
                java.util.List<java.lang.String> r10 = com.oplus.gallery.photoeditor.editingvvm.olive.h.Q
                r10 = 0
                r9.I(r10)
                return
            L_0x000b:
                com.oplus.gallery.photoeditor.editingvvm.olive.h r8 = r9.this$0
                com.oplus.aiunit.vision.w3e r3 = r9.$bean
                com.oplus.aiunit.vision.j5e$a$a r6 = new com.oplus.aiunit.vision.j5e$a$a
                r6.<init>(r8, r13)
                java.util.List<java.lang.String> r9 = com.oplus.gallery.photoeditor.editingvvm.olive.h.Q
                r8.getClass()
                boolean r9 = r10.isRecycled()
                if (r9 == 0) goto L_0x002e
                com.oplus.aiunit.vision.b4e r9 = com.oplus.aiunit.vision.b4e.INSTANCE
                r10 = 4
                java.lang.String r11 = "OliveVM"
                r12 = 3
                r13 = 0
                com.oplus.aiunit.vision.kg8.s(r11, r12, r13, r9, r10)
                r6.invoke(r13, r13, r13)
                goto L_0x00e9
            L_0x002e:
                com.oplus.aiunit.vision.xpa r9 = r8.c
                if (r9 == 0) goto L_0x0064
                java.lang.String r13 = ""
                java.lang.Object[] r13 = new java.lang.Object[]{r13}
                java.lang.String r0 = "OperatingVM/FindRecordsAfterNonparametric"
                java.lang.Object r9 = com.oplus.aiunit.vision.han.d(r9, r0, r13)
                java.util.List r9 = (java.util.List) r9
                if (r9 == 0) goto L_0x0064
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.ArrayList r13 = new java.util.ArrayList
                r13.<init>()
                java.util.Iterator r9 = r9.iterator()
            L_0x004d:
                boolean r0 = r9.hasNext()
                if (r0 == 0) goto L_0x0068
                java.lang.Object r0 = r9.next()
                r1 = r0
                com.oplus.aiunit.vision.yde r1 = (com.oplus.aiunit.vision.yde) r1
                boolean r1 = r1.d
                r1 = r1 ^ 1
                if (r1 == 0) goto L_0x004d
                r13.add(r0)
                goto L_0x004d
            L_0x0064:
                java.util.List r13 = kotlin.collections.CollectionsKt.emptyList()
            L_0x0068:
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>()
                java.util.Iterator r13 = r13.iterator()
            L_0x0073:
                boolean r0 = r13.hasNext()
                if (r0 == 0) goto L_0x0092
                java.lang.Object r0 = r13.next()
                r1 = r0
                com.oplus.aiunit.vision.yde r1 = (com.oplus.aiunit.vision.yde) r1
                java.util.List<java.lang.String> r2 = com.oplus.gallery.photoeditor.editingvvm.olive.h.Q
                java.lang.String r1 = r1.e()
                boolean r1 = r2.contains(r1)
                r1 = r1 ^ 1
                if (r1 == 0) goto L_0x0073
                r9.add(r0)
                goto L_0x0073
            L_0x0092:
                java.util.List r9 = kotlin.collections.CollectionsKt.toMutableList(r9)
                boolean r13 = r9.isEmpty()
                if (r13 == 0) goto L_0x00a0
                r6.invoke(r10, r11, r12)
                goto L_0x00e9
            L_0x00a0:
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.HashSet r13 = new java.util.HashSet
                r13.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r9 = r9.iterator()
            L_0x00b0:
                boolean r1 = r9.hasNext()
                if (r1 == 0) goto L_0x00cb
                java.lang.Object r1 = r9.next()
                r2 = r1
                com.oplus.aiunit.vision.yde r2 = (com.oplus.aiunit.vision.yde) r2
                java.lang.String r2 = r2.e()
                boolean r2 = r13.add(r2)
                if (r2 == 0) goto L_0x00b0
                r0.add(r1)
                goto L_0x00b0
            L_0x00cb:
                com.oplus.aiunit.vision.a4e r9 = new com.oplus.aiunit.vision.a4e
                r9.<init>()
                java.util.List r9 = kotlin.collections.CollectionsKt.sortedWith(r0, r9)
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.List r5 = kotlin.collections.CollectionsKt.reversed(r9)
                com.oplus.aiunit.vision.y3e r9 = new com.oplus.aiunit.vision.y3e
                r0 = r9
                r1 = r11
                r2 = r10
                r4 = r8
                r7 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                com.oplus.gallery.photoeditor.editingvvm.EditingVM r10 = r8.f9810a
                r10.B(r9)
            L_0x00e9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j5e.a.invoke(android.graphics.Bitmap, android.graphics.Bitmap, java.lang.Object, java.lang.Integer):void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j5e(w3e w3e, h hVar, Continuation<? super j5e> continuation) {
        super(2, continuation);
        this.$bean = w3e;
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j5e(this.$bean, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        SaveTaskException saveTaskException;
        Integer num;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = this.this$0;
            w3e w3e = this.$bean;
            try {
                Result.Companion companion = Result.Companion;
                h.q(hVar, new a(hVar, w3e), w3e, w3e.f);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            h hVar2 = this.this$0;
            Throwable r5 = Result.m102exceptionOrNullimpl(obj2);
            if (r5 != null) {
                List<String> list = h.Q;
                hVar2.I(false);
                if (r5 instanceof SaveTaskException) {
                    saveTaskException = (SaveTaskException) r5;
                } else {
                    saveTaskException = null;
                }
                if (saveTaskException != null) {
                    num = Boxing.boxInt(saveTaskException.getCode());
                } else {
                    num = null;
                }
                hVar2.J(null, null, null, num);
            }
            this.$bean.q = false;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((j5e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
