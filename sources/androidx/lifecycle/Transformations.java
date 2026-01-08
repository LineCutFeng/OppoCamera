package androidx.lifecycle;

import androidx.annotation.CheckResult;
import androidx.annotation.MainThread;
import androidx.arch.core.util.Function;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: Transformations.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0007\u001aB\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u001c\u0010\u0005\u001a\u0018\u0012\t\u0012\u0007H\u0002¢\u0006\u0002\b\u0007\u0012\t\u0012\u0007H\u0004¢\u0006\u0002\b\u00070\u0006H\u0007\u001a8\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\tH\u0007\u001aJ\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012$\u0010\u0005\u001a \u0012\t\u0012\u0007H\u0002¢\u0006\u0002\b\u0007\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u0001¢\u0006\u0002\b\u00070\u0006H\u0007\u001a>\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u00010\tH\u0007¨\u0006\f"}, d2 = {"distinctUntilChanged", "Landroidx/lifecycle/LiveData;", "X", "map", "Y", "transform", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "mapFunction", "Landroidx/arch/core/util/Function;", "switchMap", "switchMapFunction", "lifecycle-livedata_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "Transformations")
/* loaded from: classes.dex */
public final class Transformations {
    @CheckResult
    @MainThread
    @JvmName(name = "distinctUntilChanged")
    public static final <X> LiveData<X> distinctUntilChanged(LiveData<X> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (liveData.isInitialized()) {
            mediatorLiveData.setValue(liveData.getValue());
            booleanRef.element = false;
        }
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<X, Unit>(mediatorLiveData, booleanRef) { // from class: androidx.lifecycle.Transformations$distinctUntilChanged$1
            final /* synthetic */ Ref.BooleanRef $firstTime;
            final /* synthetic */ MediatorLiveData<X> $outputLiveData;

            {
                this.$outputLiveData = r1;
                this.$firstTime = r2;
            }

            @Override // kotlin.jvm.functions.Function1
            public final void invoke(X x) {
                Object value = this.$outputLiveData.getValue();
                if (this.$firstTime.element || ((value == null && x != 0) || (value != null && !Intrinsics.areEqual(value, x)))) {
                    this.$firstTime.element = false;
                    this.$outputLiveData.setValue(x);
                }
            }
        }));
        return mediatorLiveData;
    }

    @CheckResult
    @MainThread
    @JvmName(name = "map")
    public static final <X, Y> LiveData<Y> map(LiveData<X> liveData, Function1<X, Y> function1) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<X, Unit>(mediatorLiveData, function1) { // from class: androidx.lifecycle.Transformations$map$1
            final /* synthetic */ MediatorLiveData<Y> $result;
            final /* synthetic */ Function1<X, Y> $transform;

            {
                this.$result = r1;
                this.$transform = r2;
            }

            @Override // kotlin.jvm.functions.Function1
            public final void invoke(X x) {
                this.$result.setValue(this.$transform.invoke(x));
            }
        }));
        return mediatorLiveData;
    }

    @CheckResult
    @MainThread
    @JvmName(name = "switchMap")
    public static final <X, Y> LiveData<Y> switchMap(LiveData<X> liveData, Function1<X, LiveData<Y>> function1) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new Observer<X>(function1, mediatorLiveData) { // from class: androidx.lifecycle.Transformations$switchMap$1
            final /* synthetic */ MediatorLiveData<Y> $result;
            final /* synthetic */ Function1<X, LiveData<Y>> $transform;
            private LiveData<Y> liveData;

            {
                this.$transform = r1;
                this.$result = r2;
            }

            public final LiveData<Y> getLiveData() {
                return this.liveData;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: androidx.lifecycle.LiveData<Y> */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public void onChanged(X x) {
                LiveData<Y> liveData2 = (LiveData) this.$transform.invoke(x);
                Object obj = this.liveData;
                if (obj != liveData2) {
                    if (obj != null) {
                        MediatorLiveData<Y> mediatorLiveData2 = this.$result;
                        Intrinsics.checkNotNull(obj);
                        mediatorLiveData2.removeSource(obj);
                    }
                    this.liveData = liveData2;
                    if (liveData2 != 0) {
                        MediatorLiveData<Y> mediatorLiveData3 = this.$result;
                        Intrinsics.checkNotNull(liveData2);
                        mediatorLiveData3.addSource(liveData2, new Transformations$sam$androidx_lifecycle_Observer$0(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002c: INVOKE  
                              (r0v2 'mediatorLiveData3' androidx.lifecycle.MediatorLiveData<Y>)
                              (r3v2 'liveData2' androidx.lifecycle.LiveData<Y>)
                              (wrap: androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 : 0x0029: CONSTRUCTOR  (r2v2 androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 A[REMOVE]) = 
                              (wrap: androidx.lifecycle.Transformations$switchMap$1$onChanged$1 : 0x0024: CONSTRUCTOR  (r1v0 androidx.lifecycle.Transformations$switchMap$1$onChanged$1 A[REMOVE]) = 
                              (wrap: androidx.lifecycle.MediatorLiveData<Y> : 0x0022: IGET  (r2v1 androidx.lifecycle.MediatorLiveData<Y> A[REMOVE]) = (r2v0 'this' androidx.lifecycle.Transformations$switchMap$1 A[IMMUTABLE_TYPE, THIS]) androidx.lifecycle.Transformations$switchMap$1.$result androidx.lifecycle.MediatorLiveData)
                             call: androidx.lifecycle.Transformations$switchMap$1$onChanged$1.<init>(androidx.lifecycle.MediatorLiveData):void type: CONSTRUCTOR)
                             call: androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0.<init>(kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
                             type: VIRTUAL call: androidx.lifecycle.MediatorLiveData.addSource(androidx.lifecycle.LiveData, androidx.lifecycle.Observer):void in method: androidx.lifecycle.Transformations$switchMap$1.onChanged(X):void, file: classes.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: androidx.lifecycle.Transformations$switchMap$1$onChanged$1, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:711)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                            	... 31 more
                            */
                        /*
                            this = this;
                            kotlin.jvm.functions.Function1<X, androidx.lifecycle.LiveData<Y>> r0 = r2.$transform
                            java.lang.Object r3 = r0.invoke(r3)
                            androidx.lifecycle.LiveData r3 = (androidx.lifecycle.LiveData) r3
                            androidx.lifecycle.LiveData<Y> r0 = r2.liveData
                            if (r0 != r3) goto L_0x000d
                            return
                        L_0x000d:
                            if (r0 == 0) goto L_0x0017
                            androidx.lifecycle.MediatorLiveData<Y> r1 = r2.$result
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            r1.removeSource(r0)
                        L_0x0017:
                            r2.liveData = r3
                            if (r3 == 0) goto L_0x002f
                            androidx.lifecycle.MediatorLiveData<Y> r0 = r2.$result
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                            androidx.lifecycle.Transformations$switchMap$1$onChanged$1 r1 = new androidx.lifecycle.Transformations$switchMap$1$onChanged$1
                            androidx.lifecycle.MediatorLiveData<Y> r2 = r2.$result
                            r1.<init>(r2)
                            androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 r2 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0
                            r2.<init>(r1)
                            r0.addSource(r3, r2)
                        L_0x002f:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.Transformations$switchMap$1.onChanged(java.lang.Object):void");
                    }

                    public final void setLiveData(LiveData<Y> liveData2) {
                        this.liveData = liveData2;
                    }
                });
                return mediatorLiveData;
            }

            @JvmName(name = "map")
            @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
            @CheckResult
            @MainThread
            public static final /* synthetic */ LiveData map(LiveData liveData, Function function) {
                Intrinsics.checkNotNullParameter(liveData, "<this>");
                Intrinsics.checkNotNullParameter(function, "mapFunction");
                MediatorLiveData mediatorLiveData = new MediatorLiveData();
                mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1(mediatorLiveData, function) { // from class: androidx.lifecycle.Transformations$map$2
                    final /* synthetic */ Function $mapFunction;
                    final /* synthetic */ MediatorLiveData $result;

                    {
                        this.$result = r1;
                        this.$mapFunction = r2;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final void invoke(Object obj) {
                        this.$result.setValue(this.$mapFunction.apply(obj));
                    }
                }));
                return mediatorLiveData;
            }

            @JvmName(name = "switchMap")
            @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
            @CheckResult
            @MainThread
            public static final /* synthetic */ LiveData switchMap(LiveData liveData, Function function) {
                Intrinsics.checkNotNullParameter(liveData, "<this>");
                Intrinsics.checkNotNullParameter(function, "switchMapFunction");
                MediatorLiveData mediatorLiveData = new MediatorLiveData();
                mediatorLiveData.addSource(liveData, new Observer(function, mediatorLiveData) { // from class: androidx.lifecycle.Transformations$switchMap$2
                    final /* synthetic */ MediatorLiveData $result;
                    final /* synthetic */ Function $switchMapFunction;
                    private LiveData liveData;

                    {
                        this.$switchMapFunction = r1;
                        this.$result = r2;
                    }

                    public final LiveData getLiveData() {
                        return this.liveData;
                    }

                    @Override // androidx.lifecycle.Observer
                    public void onChanged(Object obj) {
                        LiveData liveData2 = (LiveData) this.$switchMapFunction.apply(obj);
                        LiveData liveData3 = this.liveData;
                        if (liveData3 != liveData2) {
                            if (liveData3 != null) {
                                MediatorLiveData mediatorLiveData2 = this.$result;
                                Intrinsics.checkNotNull(liveData3);
                                mediatorLiveData2.removeSource(liveData3);
                            }
                            this.liveData = liveData2;
                            if (liveData2 != null) {
                                MediatorLiveData mediatorLiveData3 = this.$result;
                                Intrinsics.checkNotNull(liveData2);
                                mediatorLiveData3.addSource(liveData2, new Transformations$sam$androidx_lifecycle_Observer$0(
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002c: INVOKE  
                                      (r0v2 'mediatorLiveData3' androidx.lifecycle.MediatorLiveData)
                                      (r3v2 'liveData2' androidx.lifecycle.LiveData)
                                      (wrap: androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 : 0x0029: CONSTRUCTOR  (r2v2 androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 A[REMOVE]) = 
                                      (wrap: androidx.lifecycle.Transformations$switchMap$2$onChanged$1 : 0x0024: CONSTRUCTOR  (r1v0 androidx.lifecycle.Transformations$switchMap$2$onChanged$1 A[REMOVE]) = 
                                      (wrap: androidx.lifecycle.MediatorLiveData : 0x0022: IGET  (r2v1 androidx.lifecycle.MediatorLiveData A[REMOVE]) = (r2v0 'this' androidx.lifecycle.Transformations$switchMap$2 A[IMMUTABLE_TYPE, THIS]) androidx.lifecycle.Transformations$switchMap$2.$result androidx.lifecycle.MediatorLiveData)
                                     call: androidx.lifecycle.Transformations$switchMap$2$onChanged$1.<init>(androidx.lifecycle.MediatorLiveData):void type: CONSTRUCTOR)
                                     call: androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0.<init>(kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
                                     type: VIRTUAL call: androidx.lifecycle.MediatorLiveData.addSource(androidx.lifecycle.LiveData, androidx.lifecycle.Observer):void in method: androidx.lifecycle.Transformations$switchMap$2.onChanged(java.lang.Object):void, file: classes.dex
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: androidx.lifecycle.Transformations$switchMap$2$onChanged$1, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:711)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                    	... 31 more
                                    */
                                /*
                                    this = this;
                                    androidx.arch.core.util.Function r0 = r2.$switchMapFunction
                                    java.lang.Object r3 = r0.apply(r3)
                                    androidx.lifecycle.LiveData r3 = (androidx.lifecycle.LiveData) r3
                                    androidx.lifecycle.LiveData r0 = r2.liveData
                                    if (r0 != r3) goto L_0x000d
                                    return
                                L_0x000d:
                                    if (r0 == 0) goto L_0x0017
                                    androidx.lifecycle.MediatorLiveData r1 = r2.$result
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                                    r1.removeSource(r0)
                                L_0x0017:
                                    r2.liveData = r3
                                    if (r3 == 0) goto L_0x002f
                                    androidx.lifecycle.MediatorLiveData r0 = r2.$result
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                                    androidx.lifecycle.Transformations$switchMap$2$onChanged$1 r1 = new androidx.lifecycle.Transformations$switchMap$2$onChanged$1
                                    androidx.lifecycle.MediatorLiveData r2 = r2.$result
                                    r1.<init>(r2)
                                    androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 r2 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0
                                    r2.<init>(r1)
                                    r0.addSource(r3, r2)
                                L_0x002f:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.Transformations$switchMap$2.onChanged(java.lang.Object):void");
                            }

                            public final void setLiveData(LiveData liveData2) {
                                this.liveData = liveData2;
                            }
                        });
                        return mediatorLiveData;
                    }
                }
