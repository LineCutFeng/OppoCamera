package com.oplus.gallery.framework.abilities.scan2.googlepassscan;

import android.app.Activity;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.oplus.aiunit.vision.c89;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.uic;
import com.oplus.wrapper.app.contentsuggestions.ContentClassification;
import com.oplus.wrapper.app.contentsuggestions.ContentSelection;
import com.oplus.wrapper.app.contentsuggestions.ContentSuggestionsManager;
import com.oplus.wrapper.app.contentsuggestions.SelectionsRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.apache.commons.io.IOUtils;

/* compiled from: ContentSuggestionsHelper.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b)\u0010*J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J.\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\fH\u0002J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002R\u0014\u0010\u0019\u001a\u00020\u00178\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00178\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010!\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0014\u0010#\u001a\u00020\"8\u0002XT¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b%\u0010\u001dR\u0014\u0010&\u001a\u00020\"8\u0002XT¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010'\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b'\u0010\u001dR\u0014\u0010(\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b(\u0010\u001d¨\u0006+"}, d2 = {"Lcom/oplus/gallery/framework/abilities/scan2/googlepassscan/ContentSuggestionsHelper;", "", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/c89;", "doDetect", "Lkotlin/Function1;", "", "detectResult", "detectAction", "Landroid/os/Bundle;", "buildNotifyInteractionParams", "buildProvideContextImageParams", "", "taskId", "getSuggestBundle", "getInteractionBundle", "", "Lcom/oplus/wrapper/app/contentsuggestions/ContentClassification;", "classifications", "parserClassifications", "", "getActivityName", "TAG", "Ljava/lang/String;", ContentSuggestionsHelper.SETUP, "NOTIFY_INTER_ACTION_VERSION", "I", "SUGGEST_VERSION", "BUNDLE_TYPED_VERSION", "INTERACTION_TYPE_VALUE", "INTERACTION_VERSION_CODE", "", "INTERACTION_SCREEN_SESSION_ID", "J", "INTERACTION_FOCUS_RECT_EXPAND_PX", "DETECT_TIME_OUT", "SELECTION_CONTENT_SUCCESS", "CLASSIFY_CONTENT_SUCCESS", "<init>", "()V", "scanability2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nContentSuggestionsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentSuggestionsHelper.kt\ncom/oplus/gallery/framework/abilities/scan2/googlepassscan/ContentSuggestionsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,274:1\n1855#2:275\n1855#2,2:276\n1856#2:278\n*S KotlinDebug\n*F\n+ 1 ContentSuggestionsHelper.kt\ncom/oplus/gallery/framework/abilities/scan2/googlepassscan/ContentSuggestionsHelper\n*L\n244#1:275\n247#1:276,2\n244#1:278\n*E\n"})
/* loaded from: classes9.dex */
public final class ContentSuggestionsHelper {
    private static final int BUNDLE_TYPED_VERSION = 3;
    private static final int CLASSIFY_CONTENT_SUCCESS = 0;
    private static final long DETECT_TIME_OUT = 500;
    public static final ContentSuggestionsHelper INSTANCE = new ContentSuggestionsHelper();
    private static final int INTERACTION_FOCUS_RECT_EXPAND_PX = 0;
    private static final long INTERACTION_SCREEN_SESSION_ID = 0;
    private static final int INTERACTION_TYPE_VALUE = 5;
    private static final int INTERACTION_VERSION_CODE = 1;
    private static final int NOTIFY_INTER_ACTION_VERSION = 4;
    private static final int SELECTION_CONTENT_SUCCESS = 0;
    private static final String SETUP = "SETUP";
    private static final int SUGGEST_VERSION = 6;
    private static final String TAG = "ContentSuggestionsHelper";

    private ContentSuggestionsHelper() {
    }

    private final Bundle buildNotifyInteractionParams() {
        return uic.a("Version", 4);
    }

    private final Bundle buildProvideContextImageParams(Bitmap bitmap) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ContentSuggestionsManager.EXTRA_BITMAP, bitmap);
        return bundle;
    }

    /* access modifiers changed from: private */
    public final void detectAction(Context context, Bitmap bitmap, Function1<? super c89, Unit> function1) {
        long currentTimeMillis = System.currentTimeMillis();
        kg8.c(TAG, 3, new Function0<String>(currentTimeMillis) { // from class: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$1
            final /* synthetic */ long $startDetectTime;

            {
                this.$startDetectTime = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[detectAction] startDetectTime:" + this.$startDetectTime;
            }
        });
        int i = (int) currentTimeMillis;
        ContentSuggestionsManager contentSuggestionsManager = new ContentSuggestionsManager(context);
        contentSuggestionsManager.notifyInteraction(SETUP, buildNotifyInteractionParams());
        contentSuggestionsManager.provideContextImage(i, buildProvideContextImageParams(bitmap));
        Bundle suggestBundle = getSuggestBundle(context, i);
        contentSuggestionsManager.suggestContentSelections(new SelectionsRequest.Builder(i).setExtras(suggestBundle).build(), Executors.newSingleThreadExecutor(), new ContentSuggestionsManager.SelectionsCallback(function1, suggestBundle, contentSuggestionsManager, currentTimeMillis) { // from class: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2
            final /* synthetic */ ContentSuggestionsManager $contentSuggestionsManager;
            final /* synthetic */ Function1<c89, Unit> $detectResult;
            final /* synthetic */ long $startDetectTime;
            final /* synthetic */ Bundle $suggestBundle;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.c89, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$detectResult = r1;
                this.$suggestBundle = r2;
                this.$contentSuggestionsManager = r3;
                this.$startDetectTime = r4;
            }

            public void onContentSelectionsAvailable(int i2, List<ContentSelection> list) {
                if (i2 != 0 || list == null) {
                    kg8.c("ContentSuggestionsHelper", 3, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0039: INVOKE  
                          ("ContentSuggestionsHelper")
                          (3 int)
                          (wrap: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2$onContentSelectionsAvailable$1 : 0x0033: CONSTRUCTOR  (r10v1 com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2$onContentSelectionsAvailable$1 A[REMOVE]) = 
                          (r9v0 'i2' int)
                          (wrap: long : 0x0029: INVOKE  (r4v0 long A[REMOVE]) =  type: STATIC call: java.lang.System.currentTimeMillis():long)
                          (wrap: long : 0x002f: IGET  (r6v0 long A[REMOVE]) = 
                          (r8v0 'this' com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2 A[IMMUTABLE_TYPE, THIS])
                         com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2.$startDetectTime long)
                         call: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2$onContentSelectionsAvailable$1.<init>(int, long, long):void type: CONSTRUCTOR)
                         type: STATIC call: com.oplus.aiunit.vision.kg8.c(java.lang.String, int, kotlin.jvm.functions.Function0):void in method: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2.onContentSelectionsAvailable(int, java.util.List<com.oplus.wrapper.app.contentsuggestions.ContentSelection>):void, file: classes9.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2$onContentSelectionsAvailable$1, state: NOT_LOADED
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
                        	... 23 more
                        */
                    /*
                        this = this;
                        if (r9 != 0) goto L_0x0029
                        if (r10 != 0) goto L_0x0005
                        goto L_0x0029
                    L_0x0005:
                        com.oplus.wrapper.app.contentsuggestions.ClassificationsRequest$Builder r9 = new com.oplus.wrapper.app.contentsuggestions.ClassificationsRequest$Builder
                        r9.<init>(r10)
                        android.os.Bundle r10 = r8.$suggestBundle
                        com.oplus.wrapper.app.contentsuggestions.ClassificationsRequest$Builder r9 = r9.setExtras(r10)
                        com.oplus.wrapper.app.contentsuggestions.ClassificationsRequest r9 = r9.build()
                        com.oplus.wrapper.app.contentsuggestions.ContentSuggestionsManager r10 = r8.$contentSuggestionsManager
                        java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
                        com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2$onContentSelectionsAvailable$2 r1 = new com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2$onContentSelectionsAvailable$2
                        kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.c89, kotlin.Unit> r2 = r8.$detectResult
                        long r3 = r8.$startDetectTime
                        r1.<init>(r2, r3)
                        com.oplus.wrapper.app.contentsuggestions.ContentSuggestionsManager$ClassificationsCallback r1 = (com.oplus.wrapper.app.contentsuggestions.ContentSuggestionsManager.ClassificationsCallback) r1
                        r10.classifyContentSelections(r9, r0, r1)
                        return
                    L_0x0029:
                        long r4 = java.lang.System.currentTimeMillis()
                        com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2$onContentSelectionsAvailable$1 r10 = new com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2$onContentSelectionsAvailable$1
                        long r6 = r8.$startDetectTime
                        r2 = r10
                        r3 = r9
                        r2.<init>(r3, r4, r6)
                        java.lang.String r9 = "ContentSuggestionsHelper"
                        r0 = 3
                        com.oplus.aiunit.vision.kg8.c(r9, r0, r10)
                        kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.c89, kotlin.Unit> r8 = r8.$detectResult
                        r9 = 0
                        r8.invoke(r9)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$detectAction$2.onContentSelectionsAvailable(int, java.util.List):void");
                }
            });
        }

        @JvmStatic
        public static final c89 doDetect(Context context, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            long currentTimeMillis = System.currentTimeMillis();
            kg8.c(TAG, 3, ContentSuggestionsHelper$doDetect$1.INSTANCE);
            Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new ContentSuggestionsHelper$doDetect$2(context, bitmap, atomicBoolean, objectRef, currentTimeMillis, null), 1, null);
            c89 c89 = (c89) objectRef.element;
            if (c89 == null) {
                return new c89((PendingIntent) null, true);
            }
            return c89;
        }

        private final String getActivityName() {
            Activity activity;
            nt ntVar = nt.f7752a;
            List b = nt.b();
            if (!(!b.isEmpty()) || (activity = (Activity) ((WeakReference) b.get(0)).get()) == null) {
                return "";
            }
            String className = activity.getComponentName().getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            return className;
        }

        private final Bundle getInteractionBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle("previousContents", null);
            bundle.putBoolean("requestDebugInfo", false);
            Bundle bundle2 = new Bundle();
            bundle2.putInt("value", 5);
            bundle.putBundle("interactionType", bundle2);
            bundle.putBoolean("disallowCopyPaste", false);
            bundle.putBoolean("expandFocusRect", false);
            bundle.putBoolean("isRtlContent", false);
            bundle.putInt("versionCode", 1);
            bundle.putLong("screenSessionId", 0);
            bundle.putBoolean("requestStats", false);
            bundle.putBundle("interactionEvents", null);
            bundle.putBundle("focusRect", null);
            bundle.putBoolean("isPrimaryTask", true);
            bundle.putInt("focusRectExpandPx", 0);
            return bundle;
        }

        private final Bundle getSuggestBundle(Context context, int i) {
            boolean z;
            Bundle a2 = uic.a("Version", 6);
            a2.putBundle("InteractionContext", getInteractionBundle());
            a2.putString("PackageName", context.getPackageName());
            String activityName = getActivityName();
            kg8.c(TAG, 3, new Function0<String>(activityName) { // from class: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$getSuggestBundle$1$1
                final /* synthetic */ String $name;

                {
                    this.$name = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[getSuggestBundle] name:" + this.$name;
                }
            });
            if (activityName.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                a2.putString("ActivityName", context.getPackageName() + IOUtils.DIR_SEPARATOR_UNIX + activityName);
            }
            a2.putInt("BundleTypedVersion", 3);
            a2.putBoolean("IsManagedProfile", false);
            a2.putInt("TaskId", i);
            return a2;
        }

        /* access modifiers changed from: private */
        public final List<c89> parserClassifications(List<ContentClassification> list) {
            ArrayList arrayList = new ArrayList();
            for (ContentClassification contentClassification : list) {
                Bundle extras = contentClassification.getExtras();
                if (extras != null) {
                    Intrinsics.checkNotNull(extras);
                    ArrayList<Notification.Action> parcelableArrayList = extras.getParcelableArrayList("Actions");
                    if (!(parcelableArrayList instanceof ArrayList)) {
                        parcelableArrayList = null;
                    }
                    if (parcelableArrayList != null) {
                        for (Notification.Action action : parcelableArrayList) {
                            PendingIntent pendingIntent = action.actionIntent;
                            kg8.c(TAG, 3, new Function0<String>(pendingIntent) { // from class: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$parserClassifications$1$1$1$1
                                final /* synthetic */ PendingIntent $actionIntent;

                                {
                                    this.$actionIntent = r1;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final String invoke() {
                                    return "[parserClassifications] actionIntent:" + this.$actionIntent;
                                }
                            });
                            if (pendingIntent != null) {
                                arrayList.add(new c89(pendingIntent, 2));
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
    }
