package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.gallery.photoeditor.R$id;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: EditorErrorTrackHelper.kt */
@SourceDebugExtension({"SMAP\nEditorErrorTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorErrorTrackHelper.kt\ncom/oplus/gallery/photoeditor/track/EditorErrorTrackHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,235:1\n29#2:236\n81#3:237\n*S KotlinDebug\n*F\n+ 1 EditorErrorTrackHelper.kt\ncom/oplus/gallery/photoeditor/track/EditorErrorTrackHelper\n*L\n123#1:236\n123#1:237\n*E\n"})
/* loaded from: classes10.dex */
public final class sh6 {

    /* compiled from: EditorErrorTrackHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $strategyId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$strategyId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "trackEditException: pageId is default, strategyId = " + this.$strategyId;
        }
    }

    /* compiled from: EditorErrorTrackHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.track.EditorErrorTrackHelper$trackEditException$2", f = "EditorErrorTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $code;
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ String $msg;
        final /* synthetic */ int $pageId;
        final /* synthetic */ int $strategyId;
        final /* synthetic */ int $type;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, qlc qlc, int i2, int i3, String str, int i4, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$pageId = i;
            this.$mediaItem = qlc;
            this.$type = i2;
            this.$code = i3;
            this.$msg = str;
            this.$strategyId = i4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$pageId, this.$mediaItem, this.$type, this.$code, this.$msg, this.$strategyId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                int i2 = this.$pageId;
                qlc qlc = this.$mediaItem;
                int i3 = this.$type;
                int i4 = this.$code;
                String str = this.$msg;
                int i5 = this.$strategyId;
                int i6 = 1;
                if (i5 == R$id.strategy_privacy_watermark || i5 == R$id.strategy_specific_image_quality_enhance) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && i5 != R$id.strategy_specific_ai_dereflection) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2 && i5 != R$id.strategy_specific_ai_deblur) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3 && i5 != R$id.strategy_specific_ai_eliminate) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4 && i5 != R$id.strategy_ai_best_take) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (!z5 && i5 != R$id.strategy_ai_lighting) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (!z6 && i5 != R$id.strategy_specific_passerby_eliminate) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (!z7 && i5 != R$id.strategy_specific_olive_slow_motion) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                if (!z8) {
                    if (i5 == R$id.strategy_image_quality_enhance_transform_entry) {
                        i = 2;
                    } else if (i5 == R$id.strategy_ai_id_photo_beauty) {
                        i = 3;
                    } else if (i5 == R$id.strategy_rm_ai_scenery) {
                        i = 4;
                    } else {
                        i6 = 0;
                    }
                    i6 = i;
                }
                ynm.c(kom.b, "2006025003", "2006025", null, false, new th6(i2, qlc, i3, i4, str, i6), 12);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @JvmStatic
    public static final void a(int i, int i2, String str, int i3, qlc qlc) {
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        int i5 = 0;
        if (i3 != R$id.strategy_editing_page) {
            if (i3 == R$id.strategy_transform) {
                i5 = 1;
            } else {
                if (i3 == R$id.strategy_adjustment) {
                    i4 = 2;
                } else if (i3 == R$id.strategy_filter) {
                    i4 = 3;
                } else if (i3 == R$id.strategy_olive) {
                    i4 = 13;
                } else if (i3 == R$id.strategy_text) {
                    i4 = 7;
                } else {
                    if (i3 == R$id.strategy_watermark || i3 == R$id.strategy_privacy_watermark) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i4 = 11;
                    } else if (i3 == R$id.strategy_mosaic) {
                        i4 = 8;
                    } else {
                        if (i3 == R$id.strategy_beauty || i3 == R$id.strategy_ai_id_photo_beauty) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i4 = 6;
                        } else {
                            if (i3 == R$id.strategy_image_quality_enhance || i3 == R$id.strategy_specific_image_quality_enhance) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3 && i3 != R$id.strategy_image_quality_enhance_transform_entry) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (z4) {
                                i4 = 31;
                            } else {
                                if (i3 == R$id.strategy_ai_eliminate || i3 == R$id.strategy_specific_passerby_eliminate) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (!z5 && i3 != R$id.strategy_specific_ai_eliminate) {
                                    z6 = false;
                                } else {
                                    z6 = true;
                                }
                                if (z6) {
                                    i4 = 30;
                                } else if (i3 == R$id.strategy_eliminate_pen) {
                                    i4 = 14;
                                } else if (i3 == R$id.strategy_blur) {
                                    i4 = 9;
                                } else if (i3 == R$id.strategy_sticker) {
                                    i4 = 4;
                                } else if (i3 == R$id.strategy_doodle) {
                                    i4 = 5;
                                } else if (i3 == R$id.strategy_border) {
                                    i4 = 12;
                                } else if (i3 == R$id.strategy_pm_sticker) {
                                    i4 = 10;
                                } else {
                                    if (i3 == R$id.strategy_ai_dereflection || i3 == R$id.strategy_specific_ai_dereflection) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (z7) {
                                        i4 = 33;
                                    } else {
                                        if (i3 == R$id.strategy_ai_deblur || i3 == R$id.strategy_specific_ai_deblur) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            i4 = 32;
                                        } else if (i3 == R$id.strategy_ai_composition) {
                                            i4 = 34;
                                        } else if (i3 == R$id.strategy_ai_best_take) {
                                            i4 = 35;
                                        } else if (i3 == R$id.strategy_ai_lighting) {
                                            i4 = 36;
                                        } else {
                                            if (i3 == R$id.strategy_specific_olive_slow_motion || i3 == R$id.strategy_olive_slow_motion) {
                                                i5 = 1;
                                            }
                                            if (i5 != 0) {
                                                i4 = 37;
                                            } else {
                                                i5 = -1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i5 = i4;
            }
        }
        if (i5 == -1) {
            kg8.s("PhotoEditTrackHelper", 3, null, new a(i3), 4);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new b(i5, qlc, i, i2, str, i3, null), 3, null);
        }
    }
}
