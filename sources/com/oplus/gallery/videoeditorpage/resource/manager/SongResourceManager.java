package com.oplus.gallery.videoeditorpage.resource.manager;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapController;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.bv1;
import com.oplus.aiunit.vision.c1l;
import com.oplus.aiunit.vision.cv1;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.f87;
import com.oplus.aiunit.vision.ghd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m0l;
import com.oplus.aiunit.vision.nae;
import com.oplus.aiunit.vision.oae;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.x41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.videoeditorpage.resource.data.GetSongByTagRequest;
import com.oplus.gallery.videoeditorpage.resource.data.SongByTagResponseBean;
import com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SongResourceManager.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J(\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000eH\u0016J>\u0010\u0014\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00120\u0003H\u0016J \u0010\u0015\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH\u0014J\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0016H\u0016R\u001a\u0010\u0019\u001a\u00020\u00188\u0016XD¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u00188\u0016XD¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001f8\u0016X\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/SongResourceManager;", "Lcom/oplus/aiunit/vision/bv1;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/SongItem;", "", "Lcom/oplus/gallery/videoeditorpage/resource/data/SongByTagResponseBean$SongListBean;", "songList", "convert", MapController.ITEM_LAYER_TAG, "Lcom/oplus/aiunit/vision/oae;", "listener", "Lcom/oplus/aiunit/vision/tt7;", BusinessConstants.AI_RECALL_RESOURCE_FILE, "", "handleFileDownloadFinish", "Lcom/oplus/aiunit/vision/nae;", "onLoadNetworkList", "newItems", "removeItems", "Lkotlin/Pair;", "updatedItems", "onNetworkListChanged", "onLoadFile", "Lcom/google/gson/reflect/TypeToken;", "getTypeTokenOfListItem", "", "builtinConfigPath", "Ljava/lang/String;", "getBuiltinConfigPath", "()Ljava/lang/String;", "businessKey", "getBusinessKey", "Lcom/oplus/aiunit/vision/cv1;", "resourceStorage", "Lcom/oplus/aiunit/vision/cv1;", "getResourceStorage", "()Lcom/oplus/aiunit/vision/cv1;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSongResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SongResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/SongResourceManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n29#2:224\n81#3:225\n766#4:226\n857#4,2:227\n1549#4:230\n1620#4,3:231\n1855#4,2:234\n1#5:229\n*S KotlinDebug\n*F\n+ 1 SongResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/SongResourceManager\n*L\n66#1:224\n66#1:225\n93#1:226\n93#1:227,2\n94#1:230\n94#1:231,3\n135#1:234,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SongResourceManager extends bv1<SongItem> {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_SONG_TOTAL_VERSION = "key_song_total_version";
    public static final String RESOURCE_SONG_DIRECTORY = "song";
    private static final String TAG = "SongResourceManager";
    private final String builtinConfigPath = "music/music.cfg";
    private final String businessKey = RESOURCE_SONG_DIRECTORY;
    private final cv1<SongItem> resourceStorage = new c1l();

    /* compiled from: SongResourceManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/SongResourceManager$Companion;", "", "()V", "KEY_SONG_TOTAL_VERSION", "", "RESOURCE_SONG_DIRECTORY", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SongResourceManager(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* access modifiers changed from: private */
    public final List<SongItem> convert(List<SongByTagResponseBean.SongListBean> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : getAllItems()) {
            if (((SongItem) obj).isBuiltin()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            int position = ((SongItem) it.next()).getPosition();
            while (it.hasNext()) {
                int position2 = ((SongItem) it.next()).getPosition();
                if (position < position2) {
                    position = position2;
                }
            }
            List<SongByTagResponseBean.SongListBean> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (SongByTagResponseBean.SongListBean songListBean : list2) {
                SongItem songItem = new SongItem();
                songItem.setNewResource(1);
                String songId = songListBean.getSongId();
                if (songId == null) {
                    songId = "";
                }
                songItem.setSongId(songId);
                songItem.setResourceHash(songListBean.getFileHash());
                songItem.setResourceSize(songListBean.getFileSize());
                String filePath = songListBean.getFilePath();
                if (filePath != null) {
                    String c = f87.c(filePath);
                    Intrinsics.checkNotNullExpressionValue(c, "encryptMD5ToString(...)");
                    tt7 tt7 = new tt7(getDownloadPath(RESOURCE_SONG_DIRECTORY), c);
                    if (tt7.e()) {
                        songItem.setProgress(100);
                        songItem.setResourcePath(tt7.f());
                        songItem.setDownloadState(songItem.getDownloadState() | 2);
                    }
                } else {
                    filePath = null;
                }
                songItem.setResourceUrl(filePath);
                songItem.setThumbnailUrl(songListBean.getIconPath());
                songItem.setZhName(songListBean.getZhName());
                songItem.setChName(songListBean.getChName());
                songItem.setEnName(songListBean.getEnName());
                songItem.setCategory(songListBean.getCategory());
                songItem.setBuiltin(songListBean.isPreset() ? 1 : 0);
                songItem.setSource(songListBean.getSource());
                songItem.setTag(songListBean.getTag());
                songItem.setUpdateTime(songListBean.getUpdateTime());
                songItem.setVersion(songListBean.getVersion());
                songItem.setDuration(songListBean.getAudioTimeLength());
                position++;
                songItem.setPosition(position);
                arrayList2.add(songItem);
            }
            return arrayList2;
        }
        throw new NoSuchElementException();
    }

    /* access modifiers changed from: private */
    public final void handleFileDownloadFinish(SongItem songItem, oae<? super SongItem> oae, tt7 tt7) {
        boolean z;
        if (!songItem.isNeedDownloadFile()) {
            String resourcePath = songItem.getResourcePath();
            if (resourcePath == null || resourcePath.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (oae != null) {
                    oae.onFinish(songItem);
                    return;
                }
                return;
            }
        }
        songItem.setProgress(100);
        songItem.setResourcePath(tt7.f());
        songItem.setDownloadState(songItem.getDownloadState() | 2);
        if (getResourceStorage().d(songItem) <= 0) {
            kg8.l(TAG, 3, "loadFile update data failed!", null);
            if (oae != null) {
                oae.onError(ErrorCode.DATABASE_UPDATE_ERROR, songItem);
            }
        } else if (oae != null) {
            oae.onFinish(songItem);
        }
    }

    @Override // com.oplus.aiunit.vision.bv1
    public String getBuiltinConfigPath() {
        return this.builtinConfigPath;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public String getBusinessKey() {
        return this.businessKey;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public cv1<SongItem> getResourceStorage() {
        return this.resourceStorage;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public TypeToken<List<SongItem>> getTypeTokenOfListItem() {
        return new TypeToken<List<? extends SongItem>>() { // from class: com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$getTypeTokenOfListItem$1
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.bv1
    public void onLoadNetworkList(nae<? super SongItem> nae) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        if (nae != null) {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(IDownloadAbility.class);
            } else {
                autoCloseable = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
            if (iDownloadAbility != null) {
                try {
                    String lowerCase = "VIDEO".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    m0l m0l = new m0l(lowerCase, 6);
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = th;
                    }
                    Context context3 = zt4.f13129a;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context3 = th;
                    }
                    if (iDownloadAbility.Y(context2, new x41<uhe<SongByTagResponseBean>>(nae, this) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadNetworkList$1$1$1
                        final /* synthetic */ nae<SongItem> $this_run;
                        final /* synthetic */ SongResourceManager this$0;

                        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.nae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem> */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.$this_run = r1;
                            this.this$0 = r2;
                        }

                        @Override // com.oplus.aiunit.vision.x41
                        public void onFailed(int i, String str) {
                            kg8.l("SongResourceManager", 3, dl2.a("[onFailed] code = ", i, ", msg = ", str), null);
                            this.$this_run.onError(this.this$0.rtnCodeToErrorCode(i));
                        }

                        public void onSuccess(uhe<SongByTagResponseBean> uhe) {
                            Unit unit;
                            SongByTagResponseBean b;
                            List<SongByTagResponseBean.SongListBean> items;
                            kg8.c("SongResourceManager", 3, 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0008: INVOKE  
                                  ("SongResourceManager")
                                  (3 int)
                                  (wrap: com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadNetworkList$1$1$1$onSuccess$1 : 0x0002: CONSTRUCTOR  (r0v0 com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadNetworkList$1$1$1$onSuccess$1 A[REMOVE]) = (r7v0 'uhe' com.oplus.aiunit.vision.uhe<com.oplus.gallery.videoeditorpage.resource.data.SongByTagResponseBean>) call: com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadNetworkList$1$1$1$onSuccess$1.<init>(com.oplus.aiunit.vision.uhe):void type: CONSTRUCTOR)
                                 type: STATIC call: com.oplus.aiunit.vision.kg8.c(java.lang.String, int, kotlin.jvm.functions.Function0):void in method: com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadNetworkList$1$1$1.onSuccess(com.oplus.aiunit.vision.uhe<com.oplus.gallery.videoeditorpage.resource.data.SongByTagResponseBean>):void, file: classes11.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadNetworkList$1$1$1$onSuccess$1, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                	... 15 more
                                */
                            /*
                                this = this;
                                com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadNetworkList$1$1$1$onSuccess$1 r0 = new com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadNetworkList$1$1$1$onSuccess$1
                                r0.<init>(r7)
                                java.lang.String r1 = "SongResourceManager"
                                r2 = 3
                                com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
                                if (r7 == 0) goto L_0x004a
                                java.lang.Object r7 = r7.b()
                                com.oplus.gallery.videoeditorpage.resource.data.SongByTagResponseBean r7 = (com.oplus.gallery.videoeditorpage.resource.data.SongByTagResponseBean) r7
                                if (r7 == 0) goto L_0x004a
                                java.util.List r7 = r7.getItems()
                                if (r7 == 0) goto L_0x004a
                                com.oplus.aiunit.vision.nae<com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem> r0 = r6.$this_run
                                com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager r1 = r6.this$0
                                r2 = r7
                                java.lang.Iterable r2 = (java.lang.Iterable) r2
                                java.util.Iterator r2 = r2.iterator()
                            L_0x0026:
                                boolean r3 = r2.hasNext()
                                if (r3 == 0) goto L_0x0040
                                java.lang.Object r3 = r2.next()
                                com.oplus.gallery.videoeditorpage.resource.data.SongByTagResponseBean$SongListBean r3 = (com.oplus.gallery.videoeditorpage.resource.data.SongByTagResponseBean.SongListBean) r3
                                java.lang.String r4 = r3.getZhName()
                                java.lang.String r3 = r3.getEnName()
                                com.oplus.gallery.foundation.database.helper.InsertFileNameContentType r5 = com.oplus.gallery.foundation.database.helper.InsertFileNameContentType.SONG_RESOURCE
                                com.oplus.aiunit.vision.nxh.e(r4, r3, r5)
                                goto L_0x0026
                            L_0x0040:
                                java.util.List r7 = com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager.access$convert(r1, r7)
                                r0.onLoadFinish(r7)
                                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                                goto L_0x004b
                            L_0x004a:
                                r7 = 0
                            L_0x004b:
                                if (r7 != 0) goto L_0x0054
                                com.oplus.aiunit.vision.nae<com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem> r6 = r6.$this_run
                                com.oplus.gallery.videoeditorpage.resource.util.ErrorCode r7 = com.oplus.gallery.videoeditorpage.resource.util.ErrorCode.PARAM_INVALID
                                r6.onError(r7)
                            L_0x0054:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadNetworkList$1$1$1.onSuccess(com.oplus.aiunit.vision.uhe):void");
                        }
                    }, new GetSongByTagRequest(context3, new ghd(), m0l)) != null) {
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th);
                    }
                }
            }
            nae.onError(ErrorCode.DOWNLOAD_ABILITY_NOT_EXIST);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: ImmutableList{[java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem>, java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem>, java.util.List<kotlin.Pair<com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem, com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem>>]} */
    @Override // com.oplus.aiunit.vision.bv1
    public void onNetworkListChanged(List<? extends SongItem> list, List<? extends SongItem> list2, List<? extends Pair<? extends SongItem, ? extends SongItem>> list3) {
        Intrinsics.checkNotNullParameter(list, "newItems");
        Intrinsics.checkNotNullParameter(list2, "removeItems");
        Intrinsics.checkNotNullParameter(list3, "updatedItems");
        for (SongItem songItem : list2) {
            if (songItem.getDownloadState() > 0) {
                pv7.p(songItem.getThumbnailPath());
                pv7.p(songItem.getResourcePath());
            }
        }
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            SongItem songItem2 = (SongItem) pair.getFirst();
            SongItem songItem3 = (SongItem) pair.getSecond();
            if (TextUtils.equals(songItem2.getResourceUrl(), songItem3.getResourceUrl()) && TextUtils.equals(songItem2.getResourceHash(), songItem3.getResourceHash()) && songItem2.getResourceSize() == songItem3.getResourceSize()) {
                songItem2.setDownloadState(songItem2.getDownloadState() | (songItem3.getDownloadState() & 2));
                songItem2.setResourcePath(songItem3.getResourcePath());
                songItem2.setNewResource(songItem3.getNewResource());
            }
            if (TextUtils.equals(songItem2.getThumbnailUrl(), songItem3.getThumbnailUrl())) {
                songItem2.setDownloadState(songItem2.getDownloadState() | (songItem3.getDownloadState() & 1));
                songItem2.setThumbnailPath(songItem3.getThumbnailPath());
            }
        }
    }

    public void onLoadFile(SongItem songItem, oae<? super SongItem> oae) {
        Intrinsics.checkNotNullParameter(songItem, MapController.ITEM_LAYER_TAG);
        kg8.b(TAG, 3, "loadFile, isNeedDownloadFile = " + songItem.isNeedDownloadFile() + ", item = " + songItem);
        String resourceUrl = songItem.getResourceUrl();
        if (resourceUrl == null || resourceUrl.length() == 0) {
            kg8.l(TAG, 3, "loadFile songId:" + songItem.getSongId() + " url is null!", null);
            if (oae != null) {
                oae.onError(ErrorCode.FILE_URL_IS_NULL, songItem);
                return;
            }
            return;
        }
        String c = f87.c(resourceUrl);
        Intrinsics.checkNotNullExpressionValue(c, "encryptMD5ToString(...)");
        tt7 tt7 = new tt7(getDownloadPath(RESOURCE_SONG_DIRECTORY), c);
        if (tt7.e()) {
            handleFileDownloadFinish(songItem, oae, tt7);
            return;
        }
        String f = tt7.f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        downloadNormal(songItem, resourceUrl, f, new oae<SongItem>(this, oae, tt7) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager$onLoadFile$1
            final /* synthetic */ tt7 $file;
            final /* synthetic */ oae<SongItem> $listener;
            final /* synthetic */ SongResourceManager this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem> */
            /* JADX WARN: Multi-variable type inference failed */
            {
                this.this$0 = r1;
                this.$listener = r2;
                this.$file = r3;
            }

            public void onCancel(SongItem songItem2) {
                Intrinsics.checkNotNullParameter(songItem2, MapController.ITEM_LAYER_TAG);
                oae<SongItem> oae2 = this.$listener;
                if (oae2 != null) {
                    oae2.onCancel(songItem2);
                }
            }

            public void onError(ErrorCode errorCode, SongItem songItem2) {
                Intrinsics.checkNotNullParameter(errorCode, "errCode");
                kg8.b("SongResourceManager", 3, "onError, errCode = " + errorCode);
                if (songItem2 != null) {
                    songItem2.setProgress(-1);
                }
                oae<SongItem> oae2 = this.$listener;
                if (oae2 != null) {
                    oae2.onError(errorCode, songItem2);
                }
            }

            public void onFinish(SongItem songItem2) {
                Intrinsics.checkNotNullParameter(songItem2, MapController.ITEM_LAYER_TAG);
                this.this$0.handleFileDownloadFinish(songItem2, this.$listener, this.$file);
            }

            public void onProgress(int i, SongItem songItem2) {
                Intrinsics.checkNotNullParameter(songItem2, MapController.ITEM_LAYER_TAG);
                songItem2.setProgress(i);
                oae<SongItem> oae2 = this.$listener;
                if (oae2 != null) {
                    oae2.onProgress(i, songItem2);
                }
            }
        }, false);
    }
}
