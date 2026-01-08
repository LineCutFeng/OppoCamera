package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.l9j;
import com.oplus.encryption.EncryptionFolderInfo;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MoveAlbumToSafeBoxOperation.kt */
@SourceDebugExtension({"SMAP\nMoveAlbumToSafeBoxOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveAlbumToSafeBoxOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveAlbumToSafeBoxOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,409:1\n1855#2:410\n1855#2,2:411\n1856#2:413\n1855#2,2:414\n1549#2:416\n1620#2,3:417\n*S KotlinDebug\n*F\n+ 1 MoveAlbumToSafeBoxOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveAlbumToSafeBoxOperation\n*L\n99#1:410\n109#1:411,2\n99#1:413\n139#1:414,2\n178#1:416\n178#1:417,3\n*E\n"})
/* loaded from: classes8.dex */
public final class n8d extends gxc<Unit> {
    public final ArrayList<fue> i = new ArrayList<>();
    public final ArrayList j = new ArrayList();
    public List<? extends List<EncryptionFolderInfo>> k = new ArrayList();
    public final l9j.a l = new l9j.a(0);
    public int m;
    public boolean n;
    public boolean o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n8d(HashMap hashMap, Function2 function2, Function1 function1) {
        super(false, hashMap, function2, function1);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
        Object obj;
        l9j.a aVar = this.l;
        try {
            Result.Companion companion = Result.Companion;
            aaj.b().d();
            aaj.d();
            boolean z = q9j.f8880a;
            if (bq4.e("feature_is_support_super_encryption", false, 6) && !this.o) {
                HashMap hashMap = new HashMap();
                hashMap.put("failed_count", Integer.valueOf(aVar.f6674a.size()));
                hashMap.put("filtered_count", Integer.valueOf(aVar.c));
                this.e.post(new j8d(0, this, hashMap));
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("MoveAlbumToSafeBoxOperation", "cancel err=", r0);
        }
        if (this.o) {
            this.n = true;
            kg8.b("MoveAlbumToSafeBoxOperation", 3, "is canceled");
        }
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.i);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "encrypt";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List list;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        ArrayList arrayList2;
        int i;
        List<String> subList;
        shc shc;
        String str;
        String str2;
        int i2;
        String str3;
        String str4;
        boolean z3 = false;
        if (!aaj.a()) {
            kg8.e("MoveAlbumToSafeBoxOperation", "onCheckAndPrepare, check safeBoxService failed", null);
            aaj.d();
            gxc.m(this, "result_error_get_service_null", null, new gxc.c("failed_external_dependencies_unsatisfied", "safeBoxService = null"), false, 10);
            return false;
        }
        Object obj = this.b.get("path_list");
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gxc.m(this, "result_error_no_data", null, iu.a("MoveAlbumToSafeBoxOperation", "onCheckAndPrepare, idList = null", null, "failed_param_no_data", null), false, 10);
            return false;
        }
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.j;
            if (!hasNext) {
                break;
            }
            MediaObject f = ((fue) it.next()).f();
            if (f instanceof shc) {
                shc = (shc) f;
            } else {
                shc = null;
            }
            if (shc != null) {
                str = shc.E();
            } else {
                str = null;
            }
            if (str == null) {
                str2 = "";
            } else {
                Intrinsics.checkNotNull(str);
                str2 = str;
            }
            if (shc != null) {
                i2 = shc.n0(z3);
            } else {
                int i3 = z3 ? 1 : 0;
                boolean z4 = z3 ? 1 : 0;
                boolean z5 = z3 ? 1 : 0;
                i2 = i3;
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (i2 > 0 && shc != null) {
                int i4 = z3 ? 1 : 0;
                int i5 = z3 ? 1 : 0;
                int i6 = z3 ? 1 : 0;
                List<qlc> M = shc.M(i4, i2);
                if (M != null) {
                    Intrinsics.checkNotNull(M);
                    for (qlc qlc : M) {
                        if (qlc.n() != 0) {
                            String str5 = qlc.b.b;
                            Intrinsics.checkNotNullExpressionValue(str5, "getSuffix(...)");
                            Integer s = w07.s(str5);
                            if (s != null) {
                                arrayList3.add(Integer.valueOf(s.intValue()));
                            }
                        } else {
                            String w = qlc.w();
                            Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                            arrayList4.add(w);
                        }
                        this.i.add(qlc.b);
                    }
                }
            }
            l9j.f6673a.getClass();
            Intrinsics.checkNotNullParameter(arrayList3, "galleryIds");
            ArrayList arrayList5 = new ArrayList();
            wn2.f11773a.getClass();
            wn2.c(arrayList3, arrayList5);
            l9j.e(arrayList3, arrayList5);
            ArrayList arrayList6 = new ArrayList();
            n9j n9j = new n9j(arrayList6);
            Intrinsics.checkNotNullParameter(arrayList3, "list");
            Intrinsics.checkNotNullParameter(n9j, "onBatch");
            new lz1(arrayList3, 50, n9j).a();
            kg8.b("SafeBoxDataHelper", 3, "getFilePathsWithGalleryIds, allCount = " + arrayList6.size());
            arrayList4.addAll(arrayList6);
            if (shc != null) {
                str3 = shc.k0();
            } else {
                str3 = null;
            }
            if (str3 == null) {
                str4 = "";
            } else {
                Intrinsics.checkNotNull(str3);
                str4 = str3;
            }
            arrayList.add(new EncryptionFolderInfo(str2, arrayList4, str4, null, 8, null));
            z3 = false;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            arrayList2 = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                EncryptionFolderInfo encryptionFolderInfo = (EncryptionFolderInfo) it2.next();
                List<String> imageList = encryptionFolderInfo.getImageList();
                if (imageList != null) {
                    i = imageList.size();
                } else {
                    i = 0;
                }
                if (i > 500) {
                    int i8 = 0;
                    while (i8 < i) {
                        int min = Math.min((500 - i7) + i8, i);
                        List<String> imageList2 = encryptionFolderInfo.getImageList();
                        if (!(imageList2 == null || (subList = imageList2.subList(i8, min)) == null)) {
                            arrayList8.add(new EncryptionFolderInfo(encryptionFolderInfo.getFolderName(), subList, encryptionFolderInfo.getPath(), null, 8, null));
                            int size = subList.size() + i7;
                            if (size == 500) {
                                arrayList7.add(arrayList8);
                                arrayList8 = new ArrayList();
                                i7 = 0;
                            } else {
                                i7 = size;
                            }
                        }
                        i8 = min;
                    }
                } else {
                    if (i7 + i > 500) {
                        arrayList7.add(arrayList8);
                        arrayList8 = new ArrayList();
                        i7 = 0;
                    }
                    arrayList8.add(encryptionFolderInfo);
                    i7 += i;
                }
            }
            arrayList2 = arrayList7;
            if (!arrayList8.isEmpty()) {
                arrayList7.add(arrayList8);
                arrayList2 = arrayList7;
            }
        }
        this.k = arrayList2;
        kg8.e("MoveAlbumToSafeBoxOperation", "onCheckAndPrepare, id size = " + list.size(), null);
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Object obj;
        ArrayList arrayList = new ArrayList();
        ArrayList<fue> arrayList2 = this.i;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<fue> it = arrayList2.iterator();
        while (it.hasNext()) {
            String str = it.next().b;
            Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
            arrayList3.add(Integer.valueOf(Integer.parseInt(str)));
        }
        arrayList.addAll(arrayList3);
        l9j.f6673a.getClass();
        l9j.a aVar = this.l;
        l9j.f(arrayList, aVar);
        List<String> list = aVar.f6674a;
        if (list.size() != 0 || aVar.c <= 0) {
            kg8.e("MoveAlbumToSafeBoxOperation", "startSafeBox, pathList size = " + list.size(), null);
            if (!this.n || !this.o) {
                try {
                    Result.Companion companion = Result.Companion;
                    new m8d(this, this.k).a();
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m106isSuccessimpl(obj)) {
                    Unit unit = (Unit) obj;
                    kg8.e("MoveAlbumToSafeBoxOperation", "startSafeBox, end.", null);
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    jq.a("startSafeBox, error = ", r0, "MoveAlbumToSafeBoxOperation", null);
                    this.m = 0;
                    this.n = false;
                    this.o = false;
                    gxc.m(this, "result_failed_unknown", null, new gxc.c("failed_unknown", r0.getMessage()), false, 10);
                }
            }
        } else {
            gxc.m(this, "result_error_all_file_loading", null, new gxc.c("success", "all file filter"), false, 10);
        }
        return Unit.INSTANCE;
    }
}
