package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Display;
import androidx.fragment.app.FragmentActivity;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.a7l;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.framework.abilities.hardware.IDisplay;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoContinuationPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.b;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.support.appcompat.R$anim;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuCShotActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuCShotActionRule$execute$1", f = "PhotoMenuCShotActionRule.kt", i = {0}, l = {TsExtractor.TS_STREAM_TYPE_AC3}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u241"}, s = {"L$2"})
@SourceDebugExtension({"SMAP\nPhotoMenuCShotActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuCShotActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuCShotActionRule$execute$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1#2:359\n*E\n"})
/* loaded from: classes8.dex */
public final class l3g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ o3g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l3g(Function0<Unit> function0, qlc qlc, o3g o3g, Continuation<? super l3g> continuation) {
        super(2, continuation);
        this.$onDone = function0;
        this.$mediaItem = qlc;
        this.this$0 = o3g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l3g(this.$onDone, this.$mediaItem, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bundle bundle;
        Object obj2;
        o3g o3g;
        Bundle bundle2;
        String str;
        Bundle bundle3;
        PhotoViewModel photoViewModel;
        long j;
        boolean z;
        BaseActivity baseActivity;
        boolean z2;
        boolean z3;
        Object obj3;
        Object obj4;
        Class<?> a2;
        IDisplay.a aVar;
        Integer num;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Bundle bundle4 = new Bundle();
            qlc qlc = this.$mediaItem;
            o3g = this.this$0;
            bundle4.putString("media-set-path", t1l.z0.d(qlc.n()).toString());
            bundle4.putInt("best-picture-media-id", qlc.F());
            bundle4.putString("cshot-origin_set_path", o3g.e());
            bundle4.putString("media_model_type", "/Local/CshotDetailAlbum");
            bundle4.putInt("index-hint", 0);
            this.L$0 = bundle4;
            this.L$1 = o3g;
            this.L$2 = bundle4;
            this.L$3 = "cshot_cover_thumbnail";
            this.L$4 = bundle4;
            this.label = 1;
            obj2 = o3g.r(o3g, this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            bundle3 = bundle4;
            bundle = bundle3;
            str = "cshot_cover_thumbnail";
            bundle2 = bundle;
        } else if (i == 1) {
            bundle3 = (Bundle) this.L$4;
            str = (String) this.L$3;
            bundle2 = (Bundle) this.L$2;
            o3g = (o3g) this.L$1;
            ResultKt.throwOnFailure(obj);
            bundle = (Bundle) this.L$0;
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bundle3.putBinder(str, (IBinder) obj2);
        PhotoInputArgumentsViewModel.c value = o3g.c.J().n.getValue();
        if (!(value == null || (num = value.s) == null)) {
            bundle2.putInt("init_screen_orientation", num.intValue());
        }
        bundle2.putString("media-from", o3g.g());
        o3g o3g2 = this.this$0;
        qlc qlc2 = this.$mediaItem;
        o3g2.getClass();
        boolean e = bq4.e("feature_is_support_cshot_continuation", false, 6);
        BaseFragment baseFragment = o3g2.k;
        PhotoViewModel photoViewModel2 = o3g2.c;
        if (e) {
            PhotoInputArgumentsViewModel.c value2 = photoViewModel2.J().n.getValue();
            if (value2 != null) {
                z = value2.w;
            } else {
                z = true;
            }
            if (!z) {
                FragmentActivity activity = baseFragment.getActivity();
                if (activity instanceof BaseActivity) {
                    baseActivity = (BaseActivity) activity;
                } else {
                    baseActivity = null;
                }
                if (baseActivity != null) {
                    PhotoInputArgumentsViewModel.c value3 = photoViewModel2.J().n.getValue();
                    if (value3 != null) {
                        z2 = value3.l;
                    } else {
                        z2 = false;
                    }
                    pba pba = (pba) o3g2.m.getValue();
                    if (pba != null) {
                        IDisplay p0 = pba.p0();
                        if (p0 != null) {
                            aVar = p0.d();
                        } else {
                            aVar = null;
                        }
                        z3 = !Intrinsics.areEqual(aVar, IDisplay.a.C0788a.f14136a);
                    } else {
                        z3 = false;
                    }
                    kg8.i("PhotoMenuCShotActionRule", new q3g(z2, z3), 2);
                    if (z3 || z2) {
                        kg8.e("PhotoMenuCShotActionRule", "[showContinuationTipsDeviceUnFolded]", null);
                        try {
                            Result.Companion companion = Result.Companion;
                            String string = baseActivity.getResources().getString(R$string.photopage_concisephoto_cshot_page_mask_tips_text);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            Intent intent = new Intent("action_mask");
                            intent.putExtra("oplus.intent.extra.DESCRIPTION", string);
                            Intrinsics.checkNotNullParameter(baseActivity, "<this>");
                            Display display = baseActivity.getDisplay();
                            if (display != null) {
                                i2 = display.getDisplayId();
                            }
                            ActivityOptions makeBasic = ActivityOptions.makeBasic();
                            makeBasic.setLaunchDisplayId(i2);
                            baseActivity.startActivity(intent, makeBasic.toBundle());
                            obj3 = Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj3 = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r0 = Result.m102exceptionOrNullimpl(obj3);
                        if (r0 != null) {
                            jq.a("[showContinuationTipsDeviceUnFolded] it:", r0, "PhotoMenuCShotActionRule", null);
                        }
                    } else {
                        kg8.e("PhotoMenuCShotActionRule", "[showDefaultContinuationTips]", null);
                        try {
                            Result.Companion companion3 = Result.Companion;
                            String string2 = baseActivity.getResources().getString(R$string.photopage_concisephoto_cshot_page_mask_tips_text);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            v6j b = u6j.f10683a.b(new pkh("router://photopage/cshot_activity"));
                            if (!(b == null || (a2 = b.a()) == null)) {
                                Intent intent2 = new Intent(baseActivity, a2);
                                q7b.a(268435456, intent2);
                                intent2.putExtra("oplus.intent.extra.DESCRIPTION", string2);
                                intent2.putExtras(bundle);
                                baseActivity.startActivity(intent2);
                            }
                            obj4 = Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.Companion;
                            obj4 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable r02 = Result.m102exceptionOrNullimpl(obj4);
                        if (r02 != null) {
                            jq.a("[showDefaultContinuationTips] it:", r02, "PhotoMenuCShotActionRule", null);
                        }
                    }
                    PhotoContinuationPageManagementViewModel F = photoViewModel2.F();
                    PhotoContinuationPageManagementViewModel.ContinuationInfoStyle continuationInfoStyle = PhotoContinuationPageManagementViewModel.ContinuationInfoStyle.Cshot;
                    F.getClass();
                    Intrinsics.checkNotNullParameter(continuationInfoStyle, "continuationStyle");
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    kg8.i("PhotoContinuationPageManagementViewModel", new b(continuationInfoStyle), 2);
                    bd2.f(F.c, new PhotoContinuationPageManagementViewModel.a(continuationInfoStyle, bundle));
                }
                this.$onDone.invoke();
                return Unit.INSTANCE;
            }
        }
        String w = qlc2.w();
        if (w != null) {
            Intrinsics.checkNotNull(w);
            int F2 = qlc2.F();
            String l = new tt7(w).l();
            Intrinsics.checkNotNullExpressionValue(l, "getParent(...)");
            String substring = l.substring(StringsKt__StringsKt.lastIndexOf$default(l, "/", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            Long longOrNull = StringsKt.toLongOrNull(substring);
            if (longOrNull != null) {
                j = longOrNull.longValue();
            } else {
                j = -1;
            }
            photoViewModel = photoViewModel2;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new p3g(o3g2, F2, j, null), 2, null);
        } else {
            photoViewModel = photoViewModel2;
        }
        kg8.i("PhotoMenuCShotActionRule", r3g.INSTANCE, 2);
        new a7l.a((Object) o3g2.k, bundle, new pkh("router://photopage/cshot_activity"), (Integer) 4, (Bundle) null, false, false, (Function1) null, (int) Downloads.Impl.STATUS_HTTP_EXCEPTION).a();
        FragmentActivity activity2 = baseFragment.getActivity();
        if (activity2 != null) {
            activity2.overridePendingTransition(R$anim.coui_open_slide_enter, com.oplus.gallery.basebiz.R$anim.business_lib_open_slide_exit_no_alpha);
        }
        photoViewModel.S().p0 = true;
        PhotoPageManagementViewModel.I(photoViewModel.S().h, PhotoPageManagementViewModel.JumpablePage.CSHOT_PAGE);
        kg8.i("PhotoMenuCShotActionRule", s3g.INSTANCE, 2);
        this.$onDone.invoke();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l3g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
