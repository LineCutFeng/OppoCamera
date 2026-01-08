package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.as7;
import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: IsFavoriteObserver.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.favorite.IsFavoriteObserver$processUpdate$1", f = "IsFavoriteObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nIsFavoriteObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IsFavoriteObserver.kt\ncom/oplus/gallery/business_lib/model/data/favorite/IsFavoriteObserver$processUpdate$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1855#2,2:93\n*S KotlinDebug\n*F\n+ 1 IsFavoriteObserver.kt\ncom/oplus/gallery/business_lib/model/data/favorite/IsFavoriteObserver$processUpdate$1\n*L\n49#1:93,2\n*E\n"})
/* loaded from: classes8.dex */
public final class zab extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Pair<ContentValues, ContentValues>> $contentValuePairList;
    int label;
    final /* synthetic */ yab this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zab(List<Pair<ContentValues, ContentValues>> list, yab yab, Continuation<? super zab> continuation) {
        super(2, continuation);
        this.$contentValuePairList = list;
        this.this$0 = yab;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zab(this.$contentValuePairList, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num;
        Integer num2;
        boolean z;
        boolean z2;
        boolean z3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ArrayList<as7.a> a2 = tu4.a(obj);
            ArrayList<as7.a> arrayList = new ArrayList();
            yab yab = this.this$0;
            Iterator<T> it = this.$contentValuePairList.iterator();
            while (true) {
                boolean z4 = false;
                if (!it.hasNext()) {
                    break;
                }
                Pair pair = (Pair) it.next();
                Integer asInteger = ((ContentValues) pair.getFirst()).getAsInteger(GalleryOpenProvider.COLUMN_MEDIA_ID);
                if (asInteger != null) {
                    Intrinsics.checkNotNull(asInteger);
                    int intValue = asInteger.intValue();
                    ContentValues contentValues = (ContentValues) pair.getSecond();
                    Integer num3 = null;
                    if (contentValues != null) {
                        num = contentValues.getAsInteger(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        Intrinsics.checkNotNull(num);
                        int intValue2 = num.intValue();
                        Integer asInteger2 = ((ContentValues) pair.getFirst()).getAsInteger("is_favorite");
                        if (asInteger2 != null) {
                            Intrinsics.checkNotNull(asInteger2);
                            int intValue3 = asInteger2.intValue();
                            ContentValues contentValues2 = (ContentValues) pair.getSecond();
                            if (contentValues2 != null) {
                                num2 = contentValues2.getAsInteger("is_favorite");
                            } else {
                                num2 = null;
                            }
                            if (num2 != null) {
                                Intrinsics.checkNotNull(num2);
                                int intValue4 = num2.intValue();
                                Integer asInteger3 = ((ContentValues) pair.getFirst()).getAsInteger("is_trashed");
                                if (asInteger3 != null) {
                                    Intrinsics.checkNotNull(asInteger3);
                                    int intValue5 = asInteger3.intValue();
                                    ContentValues contentValues3 = (ContentValues) pair.getSecond();
                                    if (contentValues3 != null) {
                                        num3 = contentValues3.getAsInteger("is_trashed");
                                    }
                                    if (num3 != null) {
                                        Intrinsics.checkNotNull(num3);
                                        int intValue6 = num3.intValue();
                                        if (intValue > 0) {
                                            Integer boxInt = Boxing.boxInt(intValue2);
                                            Integer boxInt2 = Boxing.boxInt(intValue4);
                                            Integer boxInt3 = Boxing.boxInt(intValue6);
                                            yab.getClass();
                                            if (boxInt != null && intValue == boxInt.intValue()) {
                                                z = false;
                                            } else {
                                                z = true;
                                            }
                                            if (boxInt2 != null && intValue3 == boxInt2.intValue()) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                            if (boxInt3 != null && intValue5 == boxInt3.intValue()) {
                                                z3 = false;
                                            } else {
                                                z3 = true;
                                            }
                                            if (z || z2 || z3) {
                                                z4 = true;
                                            }
                                            if (z4) {
                                                as7.a aVar = new as7.a();
                                                aVar.b = intValue;
                                                if (intValue3 == 1) {
                                                    a2.add(aVar);
                                                } else {
                                                    arrayList.add(aVar);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if ((!a2.isEmpty()) && !a2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (as7.a aVar2 : a2) {
                    arrayList2.add(String.valueOf(aVar2.b));
                }
                int[] iArr = new int[1];
                long currentTimeMillis = System.currentTimeMillis();
                yr7 yr7 = new Function1(iArr) { // from class: com.oplus.aiunit.vision.yr7

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int[] f12680a;

                    {
                        this.f12680a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        List list = (List) obj2;
                        int[] iArr2 = this.f12680a;
                        int i = iArr2[0];
                        h6n.a aVar3 = new h6n.a();
                        aVar3.f6623a = 3;
                        aVar3.b = 0;
                        aVar3.g = ut1.c(list.size(), "_id").toString();
                        aVar3.h = (String[]) list.toArray(new String[0]);
                        aVar3.f = new j61();
                        iArr2[0] = aVar3.a().a().intValue() + i;
                        return Collections.emptyList();
                    }
                };
                Intrinsics.checkNotNullParameter(arrayList2, "list");
                Intrinsics.checkNotNullParameter(yr7, "onBatch");
                Intrinsics.checkNotNullParameter(arrayList2, "list");
                Intrinsics.checkNotNullParameter(yr7, "onBatch");
                new lz1(arrayList2, 999, yr7).a();
                StringBuilder sb = new StringBuilder("addToMediaStoreFavorites count: ");
                sb.append(iArr[0]);
                sb.append(" , cost: ");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                sb.append("ms");
                kg8.b("FavoritesProviderHelper", 3, sb.toString());
            }
            if ((!arrayList.isEmpty()) && !arrayList.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (as7.a aVar3 : arrayList) {
                    arrayList3.add(String.valueOf(aVar3.b));
                }
                int[] iArr2 = new int[1];
                long currentTimeMillis2 = System.currentTimeMillis();
                xr7 xr7 = new Function1(iArr2) { // from class: com.oplus.aiunit.vision.xr7

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int[] f12236a;

                    {
                        this.f12236a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        List list = (List) obj2;
                        int[] iArr3 = this.f12236a;
                        int i = iArr3[0];
                        h6n.a aVar4 = new h6n.a();
                        aVar4.f6623a = 3;
                        aVar4.b = 0;
                        aVar4.g = ut1.c(list.size(), "_id").toString();
                        aVar4.h = (String[]) list.toArray(new String[0]);
                        aVar4.f = new zr7(0);
                        iArr3[0] = aVar4.a().a().intValue() + i;
                        return Collections.emptyList();
                    }
                };
                Intrinsics.checkNotNullParameter(arrayList3, "list");
                Intrinsics.checkNotNullParameter(xr7, "onBatch");
                Intrinsics.checkNotNullParameter(arrayList3, "list");
                Intrinsics.checkNotNullParameter(xr7, "onBatch");
                new lz1(arrayList3, 999, xr7).a();
                StringBuilder sb2 = new StringBuilder("removeFromMediaStoreFavorites count: ");
                sb2.append(iArr2[0]);
                sb2.append(" , cost: ");
                kg8 kg82 = kg8.f6299a;
                sb2.append(System.currentTimeMillis() - currentTimeMillis2);
                sb2.append("ms");
                kg8.b("FavoritesProviderHelper", 3, sb2.toString());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zab) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
