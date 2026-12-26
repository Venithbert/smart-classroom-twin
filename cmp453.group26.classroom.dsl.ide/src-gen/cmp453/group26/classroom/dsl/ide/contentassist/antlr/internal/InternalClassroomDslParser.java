package cmp453.group26.classroom.dsl.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import cmp453.group26.classroom.dsl.services.ClassroomDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalClassroomDslParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'ACTIVE'", "'INACTIVE'", "'OCCUPANCY'", "'TEMPERATURE'", "'ILLUMINANCE'", "'OCCUPANCY_PERCENT'", "'MONDAY'", "'TUESDAY'", "'WEDNESDAY'", "'THURSDAY'", "'FRIDAY'", "'SATURDAY'", "'SUNDAY'", "'OFF'", "'HEATING'", "'COOLING'", "'AUTOMATIC'", "'=='", "'>'", "'<'", "'TURN_ON'", "'TURN_OFF'", "'campus'", "'{'", "'}'", "'classroom'", "'capacity'", "'floor'", "'projector'", "'state'", "'light'", "'hvac'", "'mode'", "'sensor'", "'type'", "'interval'", "'min'", "'course'", "'enrolled'", "'slot'", "'from'", "'to'", "'in'", "'rule'", "'for'", "'when'", "'and'", "'then'", "'power'", "'set'", "'notify'", "'simulation'", "'start'", "'duration'", "'step'", "'-'", "'.'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__59=59;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__55=55;
    public static final int T__12=12;
    public static final int T__56=56;
    public static final int T__13=13;
    public static final int T__57=57;
    public static final int T__14=14;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__60=60;
    public static final int T__61=61;
    public static final int RULE_ID=4;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=5;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int T__66=66;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__67=67;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__62=62;
    public static final int T__63=63;
    public static final int T__20=20;
    public static final int T__64=64;
    public static final int T__21=21;
    public static final int T__65=65;
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalClassroomDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalClassroomDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalClassroomDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalClassroomDsl.g"; }


    	private ClassroomDslGrammarAccess grammarAccess;

    	public void setGrammarAccess(ClassroomDslGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleCampusTwin"
    // InternalClassroomDsl.g:53:1: entryRuleCampusTwin : ruleCampusTwin EOF ;
    public final void entryRuleCampusTwin() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:54:1: ( ruleCampusTwin EOF )
            // InternalClassroomDsl.g:55:1: ruleCampusTwin EOF
            {
             before(grammarAccess.getCampusTwinRule()); 
            pushFollow(FOLLOW_1);
            ruleCampusTwin();

            state._fsp--;

             after(grammarAccess.getCampusTwinRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCampusTwin"


    // $ANTLR start "ruleCampusTwin"
    // InternalClassroomDsl.g:62:1: ruleCampusTwin : ( ( rule__CampusTwin__Group__0 ) ) ;
    public final void ruleCampusTwin() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:66:2: ( ( ( rule__CampusTwin__Group__0 ) ) )
            // InternalClassroomDsl.g:67:2: ( ( rule__CampusTwin__Group__0 ) )
            {
            // InternalClassroomDsl.g:67:2: ( ( rule__CampusTwin__Group__0 ) )
            // InternalClassroomDsl.g:68:3: ( rule__CampusTwin__Group__0 )
            {
             before(grammarAccess.getCampusTwinAccess().getGroup()); 
            // InternalClassroomDsl.g:69:3: ( rule__CampusTwin__Group__0 )
            // InternalClassroomDsl.g:69:4: rule__CampusTwin__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CampusTwin__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCampusTwinAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCampusTwin"


    // $ANTLR start "entryRuleClassroom"
    // InternalClassroomDsl.g:78:1: entryRuleClassroom : ruleClassroom EOF ;
    public final void entryRuleClassroom() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:79:1: ( ruleClassroom EOF )
            // InternalClassroomDsl.g:80:1: ruleClassroom EOF
            {
             before(grammarAccess.getClassroomRule()); 
            pushFollow(FOLLOW_1);
            ruleClassroom();

            state._fsp--;

             after(grammarAccess.getClassroomRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleClassroom"


    // $ANTLR start "ruleClassroom"
    // InternalClassroomDsl.g:87:1: ruleClassroom : ( ( rule__Classroom__Group__0 ) ) ;
    public final void ruleClassroom() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:91:2: ( ( ( rule__Classroom__Group__0 ) ) )
            // InternalClassroomDsl.g:92:2: ( ( rule__Classroom__Group__0 ) )
            {
            // InternalClassroomDsl.g:92:2: ( ( rule__Classroom__Group__0 ) )
            // InternalClassroomDsl.g:93:3: ( rule__Classroom__Group__0 )
            {
             before(grammarAccess.getClassroomAccess().getGroup()); 
            // InternalClassroomDsl.g:94:3: ( rule__Classroom__Group__0 )
            // InternalClassroomDsl.g:94:4: rule__Classroom__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Classroom__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getClassroomAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleClassroom"


    // $ANTLR start "entryRuleEquipment"
    // InternalClassroomDsl.g:103:1: entryRuleEquipment : ruleEquipment EOF ;
    public final void entryRuleEquipment() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:104:1: ( ruleEquipment EOF )
            // InternalClassroomDsl.g:105:1: ruleEquipment EOF
            {
             before(grammarAccess.getEquipmentRule()); 
            pushFollow(FOLLOW_1);
            ruleEquipment();

            state._fsp--;

             after(grammarAccess.getEquipmentRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEquipment"


    // $ANTLR start "ruleEquipment"
    // InternalClassroomDsl.g:112:1: ruleEquipment : ( ( rule__Equipment__Alternatives ) ) ;
    public final void ruleEquipment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:116:2: ( ( ( rule__Equipment__Alternatives ) ) )
            // InternalClassroomDsl.g:117:2: ( ( rule__Equipment__Alternatives ) )
            {
            // InternalClassroomDsl.g:117:2: ( ( rule__Equipment__Alternatives ) )
            // InternalClassroomDsl.g:118:3: ( rule__Equipment__Alternatives )
            {
             before(grammarAccess.getEquipmentAccess().getAlternatives()); 
            // InternalClassroomDsl.g:119:3: ( rule__Equipment__Alternatives )
            // InternalClassroomDsl.g:119:4: rule__Equipment__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Equipment__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getEquipmentAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEquipment"


    // $ANTLR start "entryRuleProjector"
    // InternalClassroomDsl.g:128:1: entryRuleProjector : ruleProjector EOF ;
    public final void entryRuleProjector() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:129:1: ( ruleProjector EOF )
            // InternalClassroomDsl.g:130:1: ruleProjector EOF
            {
             before(grammarAccess.getProjectorRule()); 
            pushFollow(FOLLOW_1);
            ruleProjector();

            state._fsp--;

             after(grammarAccess.getProjectorRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleProjector"


    // $ANTLR start "ruleProjector"
    // InternalClassroomDsl.g:137:1: ruleProjector : ( ( rule__Projector__Group__0 ) ) ;
    public final void ruleProjector() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:141:2: ( ( ( rule__Projector__Group__0 ) ) )
            // InternalClassroomDsl.g:142:2: ( ( rule__Projector__Group__0 ) )
            {
            // InternalClassroomDsl.g:142:2: ( ( rule__Projector__Group__0 ) )
            // InternalClassroomDsl.g:143:3: ( rule__Projector__Group__0 )
            {
             before(grammarAccess.getProjectorAccess().getGroup()); 
            // InternalClassroomDsl.g:144:3: ( rule__Projector__Group__0 )
            // InternalClassroomDsl.g:144:4: rule__Projector__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Projector__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getProjectorAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleProjector"


    // $ANTLR start "entryRuleLight"
    // InternalClassroomDsl.g:153:1: entryRuleLight : ruleLight EOF ;
    public final void entryRuleLight() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:154:1: ( ruleLight EOF )
            // InternalClassroomDsl.g:155:1: ruleLight EOF
            {
             before(grammarAccess.getLightRule()); 
            pushFollow(FOLLOW_1);
            ruleLight();

            state._fsp--;

             after(grammarAccess.getLightRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleLight"


    // $ANTLR start "ruleLight"
    // InternalClassroomDsl.g:162:1: ruleLight : ( ( rule__Light__Group__0 ) ) ;
    public final void ruleLight() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:166:2: ( ( ( rule__Light__Group__0 ) ) )
            // InternalClassroomDsl.g:167:2: ( ( rule__Light__Group__0 ) )
            {
            // InternalClassroomDsl.g:167:2: ( ( rule__Light__Group__0 ) )
            // InternalClassroomDsl.g:168:3: ( rule__Light__Group__0 )
            {
             before(grammarAccess.getLightAccess().getGroup()); 
            // InternalClassroomDsl.g:169:3: ( rule__Light__Group__0 )
            // InternalClassroomDsl.g:169:4: rule__Light__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Light__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getLightAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleLight"


    // $ANTLR start "entryRuleHVAC"
    // InternalClassroomDsl.g:178:1: entryRuleHVAC : ruleHVAC EOF ;
    public final void entryRuleHVAC() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:179:1: ( ruleHVAC EOF )
            // InternalClassroomDsl.g:180:1: ruleHVAC EOF
            {
             before(grammarAccess.getHVACRule()); 
            pushFollow(FOLLOW_1);
            ruleHVAC();

            state._fsp--;

             after(grammarAccess.getHVACRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleHVAC"


    // $ANTLR start "ruleHVAC"
    // InternalClassroomDsl.g:187:1: ruleHVAC : ( ( rule__HVAC__Group__0 ) ) ;
    public final void ruleHVAC() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:191:2: ( ( ( rule__HVAC__Group__0 ) ) )
            // InternalClassroomDsl.g:192:2: ( ( rule__HVAC__Group__0 ) )
            {
            // InternalClassroomDsl.g:192:2: ( ( rule__HVAC__Group__0 ) )
            // InternalClassroomDsl.g:193:3: ( rule__HVAC__Group__0 )
            {
             before(grammarAccess.getHVACAccess().getGroup()); 
            // InternalClassroomDsl.g:194:3: ( rule__HVAC__Group__0 )
            // InternalClassroomDsl.g:194:4: rule__HVAC__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__HVAC__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getHVACAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleHVAC"


    // $ANTLR start "entryRuleSensor"
    // InternalClassroomDsl.g:203:1: entryRuleSensor : ruleSensor EOF ;
    public final void entryRuleSensor() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:204:1: ( ruleSensor EOF )
            // InternalClassroomDsl.g:205:1: ruleSensor EOF
            {
             before(grammarAccess.getSensorRule()); 
            pushFollow(FOLLOW_1);
            ruleSensor();

            state._fsp--;

             after(grammarAccess.getSensorRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSensor"


    // $ANTLR start "ruleSensor"
    // InternalClassroomDsl.g:212:1: ruleSensor : ( ( rule__Sensor__Group__0 ) ) ;
    public final void ruleSensor() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:216:2: ( ( ( rule__Sensor__Group__0 ) ) )
            // InternalClassroomDsl.g:217:2: ( ( rule__Sensor__Group__0 ) )
            {
            // InternalClassroomDsl.g:217:2: ( ( rule__Sensor__Group__0 ) )
            // InternalClassroomDsl.g:218:3: ( rule__Sensor__Group__0 )
            {
             before(grammarAccess.getSensorAccess().getGroup()); 
            // InternalClassroomDsl.g:219:3: ( rule__Sensor__Group__0 )
            // InternalClassroomDsl.g:219:4: rule__Sensor__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Sensor__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSensorAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSensor"


    // $ANTLR start "entryRuleCourse"
    // InternalClassroomDsl.g:228:1: entryRuleCourse : ruleCourse EOF ;
    public final void entryRuleCourse() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:229:1: ( ruleCourse EOF )
            // InternalClassroomDsl.g:230:1: ruleCourse EOF
            {
             before(grammarAccess.getCourseRule()); 
            pushFollow(FOLLOW_1);
            ruleCourse();

            state._fsp--;

             after(grammarAccess.getCourseRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCourse"


    // $ANTLR start "ruleCourse"
    // InternalClassroomDsl.g:237:1: ruleCourse : ( ( rule__Course__Group__0 ) ) ;
    public final void ruleCourse() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:241:2: ( ( ( rule__Course__Group__0 ) ) )
            // InternalClassroomDsl.g:242:2: ( ( rule__Course__Group__0 ) )
            {
            // InternalClassroomDsl.g:242:2: ( ( rule__Course__Group__0 ) )
            // InternalClassroomDsl.g:243:3: ( rule__Course__Group__0 )
            {
             before(grammarAccess.getCourseAccess().getGroup()); 
            // InternalClassroomDsl.g:244:3: ( rule__Course__Group__0 )
            // InternalClassroomDsl.g:244:4: rule__Course__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Course__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCourseAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCourse"


    // $ANTLR start "entryRuleScheduleSlot"
    // InternalClassroomDsl.g:253:1: entryRuleScheduleSlot : ruleScheduleSlot EOF ;
    public final void entryRuleScheduleSlot() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:254:1: ( ruleScheduleSlot EOF )
            // InternalClassroomDsl.g:255:1: ruleScheduleSlot EOF
            {
             before(grammarAccess.getScheduleSlotRule()); 
            pushFollow(FOLLOW_1);
            ruleScheduleSlot();

            state._fsp--;

             after(grammarAccess.getScheduleSlotRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleScheduleSlot"


    // $ANTLR start "ruleScheduleSlot"
    // InternalClassroomDsl.g:262:1: ruleScheduleSlot : ( ( rule__ScheduleSlot__Group__0 ) ) ;
    public final void ruleScheduleSlot() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:266:2: ( ( ( rule__ScheduleSlot__Group__0 ) ) )
            // InternalClassroomDsl.g:267:2: ( ( rule__ScheduleSlot__Group__0 ) )
            {
            // InternalClassroomDsl.g:267:2: ( ( rule__ScheduleSlot__Group__0 ) )
            // InternalClassroomDsl.g:268:3: ( rule__ScheduleSlot__Group__0 )
            {
             before(grammarAccess.getScheduleSlotAccess().getGroup()); 
            // InternalClassroomDsl.g:269:3: ( rule__ScheduleSlot__Group__0 )
            // InternalClassroomDsl.g:269:4: rule__ScheduleSlot__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getScheduleSlotAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleScheduleSlot"


    // $ANTLR start "entryRuleAutomationRule"
    // InternalClassroomDsl.g:278:1: entryRuleAutomationRule : ruleAutomationRule EOF ;
    public final void entryRuleAutomationRule() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:279:1: ( ruleAutomationRule EOF )
            // InternalClassroomDsl.g:280:1: ruleAutomationRule EOF
            {
             before(grammarAccess.getAutomationRuleRule()); 
            pushFollow(FOLLOW_1);
            ruleAutomationRule();

            state._fsp--;

             after(grammarAccess.getAutomationRuleRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAutomationRule"


    // $ANTLR start "ruleAutomationRule"
    // InternalClassroomDsl.g:287:1: ruleAutomationRule : ( ( rule__AutomationRule__Group__0 ) ) ;
    public final void ruleAutomationRule() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:291:2: ( ( ( rule__AutomationRule__Group__0 ) ) )
            // InternalClassroomDsl.g:292:2: ( ( rule__AutomationRule__Group__0 ) )
            {
            // InternalClassroomDsl.g:292:2: ( ( rule__AutomationRule__Group__0 ) )
            // InternalClassroomDsl.g:293:3: ( rule__AutomationRule__Group__0 )
            {
             before(grammarAccess.getAutomationRuleAccess().getGroup()); 
            // InternalClassroomDsl.g:294:3: ( rule__AutomationRule__Group__0 )
            // InternalClassroomDsl.g:294:4: rule__AutomationRule__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getAutomationRuleAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAutomationRule"


    // $ANTLR start "entryRuleCondition"
    // InternalClassroomDsl.g:303:1: entryRuleCondition : ruleCondition EOF ;
    public final void entryRuleCondition() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:304:1: ( ruleCondition EOF )
            // InternalClassroomDsl.g:305:1: ruleCondition EOF
            {
             before(grammarAccess.getConditionRule()); 
            pushFollow(FOLLOW_1);
            ruleCondition();

            state._fsp--;

             after(grammarAccess.getConditionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCondition"


    // $ANTLR start "ruleCondition"
    // InternalClassroomDsl.g:312:1: ruleCondition : ( ( rule__Condition__Group__0 ) ) ;
    public final void ruleCondition() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:316:2: ( ( ( rule__Condition__Group__0 ) ) )
            // InternalClassroomDsl.g:317:2: ( ( rule__Condition__Group__0 ) )
            {
            // InternalClassroomDsl.g:317:2: ( ( rule__Condition__Group__0 ) )
            // InternalClassroomDsl.g:318:3: ( rule__Condition__Group__0 )
            {
             before(grammarAccess.getConditionAccess().getGroup()); 
            // InternalClassroomDsl.g:319:3: ( rule__Condition__Group__0 )
            // InternalClassroomDsl.g:319:4: rule__Condition__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Condition__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getConditionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCondition"


    // $ANTLR start "entryRuleAction"
    // InternalClassroomDsl.g:328:1: entryRuleAction : ruleAction EOF ;
    public final void entryRuleAction() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:329:1: ( ruleAction EOF )
            // InternalClassroomDsl.g:330:1: ruleAction EOF
            {
             before(grammarAccess.getActionRule()); 
            pushFollow(FOLLOW_1);
            ruleAction();

            state._fsp--;

             after(grammarAccess.getActionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAction"


    // $ANTLR start "ruleAction"
    // InternalClassroomDsl.g:337:1: ruleAction : ( ( rule__Action__Alternatives ) ) ;
    public final void ruleAction() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:341:2: ( ( ( rule__Action__Alternatives ) ) )
            // InternalClassroomDsl.g:342:2: ( ( rule__Action__Alternatives ) )
            {
            // InternalClassroomDsl.g:342:2: ( ( rule__Action__Alternatives ) )
            // InternalClassroomDsl.g:343:3: ( rule__Action__Alternatives )
            {
             before(grammarAccess.getActionAccess().getAlternatives()); 
            // InternalClassroomDsl.g:344:3: ( rule__Action__Alternatives )
            // InternalClassroomDsl.g:344:4: rule__Action__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Action__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getActionAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAction"


    // $ANTLR start "entryRulePowerAction"
    // InternalClassroomDsl.g:353:1: entryRulePowerAction : rulePowerAction EOF ;
    public final void entryRulePowerAction() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:354:1: ( rulePowerAction EOF )
            // InternalClassroomDsl.g:355:1: rulePowerAction EOF
            {
             before(grammarAccess.getPowerActionRule()); 
            pushFollow(FOLLOW_1);
            rulePowerAction();

            state._fsp--;

             after(grammarAccess.getPowerActionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRulePowerAction"


    // $ANTLR start "rulePowerAction"
    // InternalClassroomDsl.g:362:1: rulePowerAction : ( ( rule__PowerAction__Group__0 ) ) ;
    public final void rulePowerAction() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:366:2: ( ( ( rule__PowerAction__Group__0 ) ) )
            // InternalClassroomDsl.g:367:2: ( ( rule__PowerAction__Group__0 ) )
            {
            // InternalClassroomDsl.g:367:2: ( ( rule__PowerAction__Group__0 ) )
            // InternalClassroomDsl.g:368:3: ( rule__PowerAction__Group__0 )
            {
             before(grammarAccess.getPowerActionAccess().getGroup()); 
            // InternalClassroomDsl.g:369:3: ( rule__PowerAction__Group__0 )
            // InternalClassroomDsl.g:369:4: rule__PowerAction__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__PowerAction__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getPowerActionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePowerAction"


    // $ANTLR start "entryRuleSetHvacModeAction"
    // InternalClassroomDsl.g:378:1: entryRuleSetHvacModeAction : ruleSetHvacModeAction EOF ;
    public final void entryRuleSetHvacModeAction() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:379:1: ( ruleSetHvacModeAction EOF )
            // InternalClassroomDsl.g:380:1: ruleSetHvacModeAction EOF
            {
             before(grammarAccess.getSetHvacModeActionRule()); 
            pushFollow(FOLLOW_1);
            ruleSetHvacModeAction();

            state._fsp--;

             after(grammarAccess.getSetHvacModeActionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSetHvacModeAction"


    // $ANTLR start "ruleSetHvacModeAction"
    // InternalClassroomDsl.g:387:1: ruleSetHvacModeAction : ( ( rule__SetHvacModeAction__Group__0 ) ) ;
    public final void ruleSetHvacModeAction() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:391:2: ( ( ( rule__SetHvacModeAction__Group__0 ) ) )
            // InternalClassroomDsl.g:392:2: ( ( rule__SetHvacModeAction__Group__0 ) )
            {
            // InternalClassroomDsl.g:392:2: ( ( rule__SetHvacModeAction__Group__0 ) )
            // InternalClassroomDsl.g:393:3: ( rule__SetHvacModeAction__Group__0 )
            {
             before(grammarAccess.getSetHvacModeActionAccess().getGroup()); 
            // InternalClassroomDsl.g:394:3: ( rule__SetHvacModeAction__Group__0 )
            // InternalClassroomDsl.g:394:4: rule__SetHvacModeAction__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__SetHvacModeAction__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSetHvacModeActionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSetHvacModeAction"


    // $ANTLR start "entryRuleNotifyAction"
    // InternalClassroomDsl.g:403:1: entryRuleNotifyAction : ruleNotifyAction EOF ;
    public final void entryRuleNotifyAction() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:404:1: ( ruleNotifyAction EOF )
            // InternalClassroomDsl.g:405:1: ruleNotifyAction EOF
            {
             before(grammarAccess.getNotifyActionRule()); 
            pushFollow(FOLLOW_1);
            ruleNotifyAction();

            state._fsp--;

             after(grammarAccess.getNotifyActionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleNotifyAction"


    // $ANTLR start "ruleNotifyAction"
    // InternalClassroomDsl.g:412:1: ruleNotifyAction : ( ( rule__NotifyAction__Group__0 ) ) ;
    public final void ruleNotifyAction() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:416:2: ( ( ( rule__NotifyAction__Group__0 ) ) )
            // InternalClassroomDsl.g:417:2: ( ( rule__NotifyAction__Group__0 ) )
            {
            // InternalClassroomDsl.g:417:2: ( ( rule__NotifyAction__Group__0 ) )
            // InternalClassroomDsl.g:418:3: ( rule__NotifyAction__Group__0 )
            {
             before(grammarAccess.getNotifyActionAccess().getGroup()); 
            // InternalClassroomDsl.g:419:3: ( rule__NotifyAction__Group__0 )
            // InternalClassroomDsl.g:419:4: rule__NotifyAction__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__NotifyAction__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getNotifyActionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleNotifyAction"


    // $ANTLR start "entryRuleSimulation"
    // InternalClassroomDsl.g:428:1: entryRuleSimulation : ruleSimulation EOF ;
    public final void entryRuleSimulation() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:429:1: ( ruleSimulation EOF )
            // InternalClassroomDsl.g:430:1: ruleSimulation EOF
            {
             before(grammarAccess.getSimulationRule()); 
            pushFollow(FOLLOW_1);
            ruleSimulation();

            state._fsp--;

             after(grammarAccess.getSimulationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSimulation"


    // $ANTLR start "ruleSimulation"
    // InternalClassroomDsl.g:437:1: ruleSimulation : ( ( rule__Simulation__Group__0 ) ) ;
    public final void ruleSimulation() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:441:2: ( ( ( rule__Simulation__Group__0 ) ) )
            // InternalClassroomDsl.g:442:2: ( ( rule__Simulation__Group__0 ) )
            {
            // InternalClassroomDsl.g:442:2: ( ( rule__Simulation__Group__0 ) )
            // InternalClassroomDsl.g:443:3: ( rule__Simulation__Group__0 )
            {
             before(grammarAccess.getSimulationAccess().getGroup()); 
            // InternalClassroomDsl.g:444:3: ( rule__Simulation__Group__0 )
            // InternalClassroomDsl.g:444:4: rule__Simulation__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Simulation__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSimulationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSimulation"


    // $ANTLR start "entryRuleCodeId"
    // InternalClassroomDsl.g:453:1: entryRuleCodeId : ruleCodeId EOF ;
    public final void entryRuleCodeId() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:454:1: ( ruleCodeId EOF )
            // InternalClassroomDsl.g:455:1: ruleCodeId EOF
            {
             before(grammarAccess.getCodeIdRule()); 
            pushFollow(FOLLOW_1);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getCodeIdRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCodeId"


    // $ANTLR start "ruleCodeId"
    // InternalClassroomDsl.g:462:1: ruleCodeId : ( ( rule__CodeId__Group__0 ) ) ;
    public final void ruleCodeId() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:466:2: ( ( ( rule__CodeId__Group__0 ) ) )
            // InternalClassroomDsl.g:467:2: ( ( rule__CodeId__Group__0 ) )
            {
            // InternalClassroomDsl.g:467:2: ( ( rule__CodeId__Group__0 ) )
            // InternalClassroomDsl.g:468:3: ( rule__CodeId__Group__0 )
            {
             before(grammarAccess.getCodeIdAccess().getGroup()); 
            // InternalClassroomDsl.g:469:3: ( rule__CodeId__Group__0 )
            // InternalClassroomDsl.g:469:4: rule__CodeId__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CodeId__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCodeIdAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCodeId"


    // $ANTLR start "entryRuleQualifiedCodeId"
    // InternalClassroomDsl.g:478:1: entryRuleQualifiedCodeId : ruleQualifiedCodeId EOF ;
    public final void entryRuleQualifiedCodeId() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:479:1: ( ruleQualifiedCodeId EOF )
            // InternalClassroomDsl.g:480:1: ruleQualifiedCodeId EOF
            {
             before(grammarAccess.getQualifiedCodeIdRule()); 
            pushFollow(FOLLOW_1);
            ruleQualifiedCodeId();

            state._fsp--;

             after(grammarAccess.getQualifiedCodeIdRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleQualifiedCodeId"


    // $ANTLR start "ruleQualifiedCodeId"
    // InternalClassroomDsl.g:487:1: ruleQualifiedCodeId : ( ( rule__QualifiedCodeId__Group__0 ) ) ;
    public final void ruleQualifiedCodeId() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:491:2: ( ( ( rule__QualifiedCodeId__Group__0 ) ) )
            // InternalClassroomDsl.g:492:2: ( ( rule__QualifiedCodeId__Group__0 ) )
            {
            // InternalClassroomDsl.g:492:2: ( ( rule__QualifiedCodeId__Group__0 ) )
            // InternalClassroomDsl.g:493:3: ( rule__QualifiedCodeId__Group__0 )
            {
             before(grammarAccess.getQualifiedCodeIdAccess().getGroup()); 
            // InternalClassroomDsl.g:494:3: ( rule__QualifiedCodeId__Group__0 )
            // InternalClassroomDsl.g:494:4: rule__QualifiedCodeId__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__QualifiedCodeId__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getQualifiedCodeIdAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleQualifiedCodeId"


    // $ANTLR start "entryRuleEInt"
    // InternalClassroomDsl.g:503:1: entryRuleEInt : ruleEInt EOF ;
    public final void entryRuleEInt() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:504:1: ( ruleEInt EOF )
            // InternalClassroomDsl.g:505:1: ruleEInt EOF
            {
             before(grammarAccess.getEIntRule()); 
            pushFollow(FOLLOW_1);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getEIntRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEInt"


    // $ANTLR start "ruleEInt"
    // InternalClassroomDsl.g:512:1: ruleEInt : ( ( rule__EInt__Group__0 ) ) ;
    public final void ruleEInt() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:516:2: ( ( ( rule__EInt__Group__0 ) ) )
            // InternalClassroomDsl.g:517:2: ( ( rule__EInt__Group__0 ) )
            {
            // InternalClassroomDsl.g:517:2: ( ( rule__EInt__Group__0 ) )
            // InternalClassroomDsl.g:518:3: ( rule__EInt__Group__0 )
            {
             before(grammarAccess.getEIntAccess().getGroup()); 
            // InternalClassroomDsl.g:519:3: ( rule__EInt__Group__0 )
            // InternalClassroomDsl.g:519:4: rule__EInt__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EInt__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEIntAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEInt"


    // $ANTLR start "entryRuleEDouble"
    // InternalClassroomDsl.g:528:1: entryRuleEDouble : ruleEDouble EOF ;
    public final void entryRuleEDouble() throws RecognitionException {
        try {
            // InternalClassroomDsl.g:529:1: ( ruleEDouble EOF )
            // InternalClassroomDsl.g:530:1: ruleEDouble EOF
            {
             before(grammarAccess.getEDoubleRule()); 
            pushFollow(FOLLOW_1);
            ruleEDouble();

            state._fsp--;

             after(grammarAccess.getEDoubleRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEDouble"


    // $ANTLR start "ruleEDouble"
    // InternalClassroomDsl.g:537:1: ruleEDouble : ( ( rule__EDouble__Group__0 ) ) ;
    public final void ruleEDouble() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:541:2: ( ( ( rule__EDouble__Group__0 ) ) )
            // InternalClassroomDsl.g:542:2: ( ( rule__EDouble__Group__0 ) )
            {
            // InternalClassroomDsl.g:542:2: ( ( rule__EDouble__Group__0 ) )
            // InternalClassroomDsl.g:543:3: ( rule__EDouble__Group__0 )
            {
             before(grammarAccess.getEDoubleAccess().getGroup()); 
            // InternalClassroomDsl.g:544:3: ( rule__EDouble__Group__0 )
            // InternalClassroomDsl.g:544:4: rule__EDouble__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EDouble__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEDoubleAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEDouble"


    // $ANTLR start "ruleOperationalState"
    // InternalClassroomDsl.g:553:1: ruleOperationalState : ( ( rule__OperationalState__Alternatives ) ) ;
    public final void ruleOperationalState() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:557:1: ( ( ( rule__OperationalState__Alternatives ) ) )
            // InternalClassroomDsl.g:558:2: ( ( rule__OperationalState__Alternatives ) )
            {
            // InternalClassroomDsl.g:558:2: ( ( rule__OperationalState__Alternatives ) )
            // InternalClassroomDsl.g:559:3: ( rule__OperationalState__Alternatives )
            {
             before(grammarAccess.getOperationalStateAccess().getAlternatives()); 
            // InternalClassroomDsl.g:560:3: ( rule__OperationalState__Alternatives )
            // InternalClassroomDsl.g:560:4: rule__OperationalState__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__OperationalState__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getOperationalStateAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleOperationalState"


    // $ANTLR start "ruleSensorType"
    // InternalClassroomDsl.g:569:1: ruleSensorType : ( ( rule__SensorType__Alternatives ) ) ;
    public final void ruleSensorType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:573:1: ( ( ( rule__SensorType__Alternatives ) ) )
            // InternalClassroomDsl.g:574:2: ( ( rule__SensorType__Alternatives ) )
            {
            // InternalClassroomDsl.g:574:2: ( ( rule__SensorType__Alternatives ) )
            // InternalClassroomDsl.g:575:3: ( rule__SensorType__Alternatives )
            {
             before(grammarAccess.getSensorTypeAccess().getAlternatives()); 
            // InternalClassroomDsl.g:576:3: ( rule__SensorType__Alternatives )
            // InternalClassroomDsl.g:576:4: rule__SensorType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__SensorType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getSensorTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSensorType"


    // $ANTLR start "ruleMetricType"
    // InternalClassroomDsl.g:585:1: ruleMetricType : ( ( rule__MetricType__Alternatives ) ) ;
    public final void ruleMetricType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:589:1: ( ( ( rule__MetricType__Alternatives ) ) )
            // InternalClassroomDsl.g:590:2: ( ( rule__MetricType__Alternatives ) )
            {
            // InternalClassroomDsl.g:590:2: ( ( rule__MetricType__Alternatives ) )
            // InternalClassroomDsl.g:591:3: ( rule__MetricType__Alternatives )
            {
             before(grammarAccess.getMetricTypeAccess().getAlternatives()); 
            // InternalClassroomDsl.g:592:3: ( rule__MetricType__Alternatives )
            // InternalClassroomDsl.g:592:4: rule__MetricType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__MetricType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getMetricTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleMetricType"


    // $ANTLR start "ruleDayOfWeek"
    // InternalClassroomDsl.g:601:1: ruleDayOfWeek : ( ( rule__DayOfWeek__Alternatives ) ) ;
    public final void ruleDayOfWeek() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:605:1: ( ( ( rule__DayOfWeek__Alternatives ) ) )
            // InternalClassroomDsl.g:606:2: ( ( rule__DayOfWeek__Alternatives ) )
            {
            // InternalClassroomDsl.g:606:2: ( ( rule__DayOfWeek__Alternatives ) )
            // InternalClassroomDsl.g:607:3: ( rule__DayOfWeek__Alternatives )
            {
             before(grammarAccess.getDayOfWeekAccess().getAlternatives()); 
            // InternalClassroomDsl.g:608:3: ( rule__DayOfWeek__Alternatives )
            // InternalClassroomDsl.g:608:4: rule__DayOfWeek__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__DayOfWeek__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getDayOfWeekAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDayOfWeek"


    // $ANTLR start "ruleHvacMode"
    // InternalClassroomDsl.g:617:1: ruleHvacMode : ( ( rule__HvacMode__Alternatives ) ) ;
    public final void ruleHvacMode() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:621:1: ( ( ( rule__HvacMode__Alternatives ) ) )
            // InternalClassroomDsl.g:622:2: ( ( rule__HvacMode__Alternatives ) )
            {
            // InternalClassroomDsl.g:622:2: ( ( rule__HvacMode__Alternatives ) )
            // InternalClassroomDsl.g:623:3: ( rule__HvacMode__Alternatives )
            {
             before(grammarAccess.getHvacModeAccess().getAlternatives()); 
            // InternalClassroomDsl.g:624:3: ( rule__HvacMode__Alternatives )
            // InternalClassroomDsl.g:624:4: rule__HvacMode__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__HvacMode__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getHvacModeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleHvacMode"


    // $ANTLR start "ruleComparisonOp"
    // InternalClassroomDsl.g:633:1: ruleComparisonOp : ( ( rule__ComparisonOp__Alternatives ) ) ;
    public final void ruleComparisonOp() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:637:1: ( ( ( rule__ComparisonOp__Alternatives ) ) )
            // InternalClassroomDsl.g:638:2: ( ( rule__ComparisonOp__Alternatives ) )
            {
            // InternalClassroomDsl.g:638:2: ( ( rule__ComparisonOp__Alternatives ) )
            // InternalClassroomDsl.g:639:3: ( rule__ComparisonOp__Alternatives )
            {
             before(grammarAccess.getComparisonOpAccess().getAlternatives()); 
            // InternalClassroomDsl.g:640:3: ( rule__ComparisonOp__Alternatives )
            // InternalClassroomDsl.g:640:4: rule__ComparisonOp__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ComparisonOp__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getComparisonOpAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleComparisonOp"


    // $ANTLR start "rulePowerCommand"
    // InternalClassroomDsl.g:649:1: rulePowerCommand : ( ( rule__PowerCommand__Alternatives ) ) ;
    public final void rulePowerCommand() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:653:1: ( ( ( rule__PowerCommand__Alternatives ) ) )
            // InternalClassroomDsl.g:654:2: ( ( rule__PowerCommand__Alternatives ) )
            {
            // InternalClassroomDsl.g:654:2: ( ( rule__PowerCommand__Alternatives ) )
            // InternalClassroomDsl.g:655:3: ( rule__PowerCommand__Alternatives )
            {
             before(grammarAccess.getPowerCommandAccess().getAlternatives()); 
            // InternalClassroomDsl.g:656:3: ( rule__PowerCommand__Alternatives )
            // InternalClassroomDsl.g:656:4: rule__PowerCommand__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__PowerCommand__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getPowerCommandAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePowerCommand"


    // $ANTLR start "rule__CampusTwin__Alternatives_3"
    // InternalClassroomDsl.g:664:1: rule__CampusTwin__Alternatives_3 : ( ( ( rule__CampusTwin__ClassroomsAssignment_3_0 ) ) | ( ( rule__CampusTwin__CoursesAssignment_3_1 ) ) | ( ( rule__CampusTwin__RulesAssignment_3_2 ) ) | ( ( rule__CampusTwin__SimulationsAssignment_3_3 ) ) );
    public final void rule__CampusTwin__Alternatives_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:668:1: ( ( ( rule__CampusTwin__ClassroomsAssignment_3_0 ) ) | ( ( rule__CampusTwin__CoursesAssignment_3_1 ) ) | ( ( rule__CampusTwin__RulesAssignment_3_2 ) ) | ( ( rule__CampusTwin__SimulationsAssignment_3_3 ) ) )
            int alt1=4;
            switch ( input.LA(1) ) {
            case 36:
                {
                alt1=1;
                }
                break;
            case 48:
                {
                alt1=2;
                }
                break;
            case 54:
                {
                alt1=3;
                }
                break;
            case 62:
                {
                alt1=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }

            switch (alt1) {
                case 1 :
                    // InternalClassroomDsl.g:669:2: ( ( rule__CampusTwin__ClassroomsAssignment_3_0 ) )
                    {
                    // InternalClassroomDsl.g:669:2: ( ( rule__CampusTwin__ClassroomsAssignment_3_0 ) )
                    // InternalClassroomDsl.g:670:3: ( rule__CampusTwin__ClassroomsAssignment_3_0 )
                    {
                     before(grammarAccess.getCampusTwinAccess().getClassroomsAssignment_3_0()); 
                    // InternalClassroomDsl.g:671:3: ( rule__CampusTwin__ClassroomsAssignment_3_0 )
                    // InternalClassroomDsl.g:671:4: rule__CampusTwin__ClassroomsAssignment_3_0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CampusTwin__ClassroomsAssignment_3_0();

                    state._fsp--;


                    }

                     after(grammarAccess.getCampusTwinAccess().getClassroomsAssignment_3_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:675:2: ( ( rule__CampusTwin__CoursesAssignment_3_1 ) )
                    {
                    // InternalClassroomDsl.g:675:2: ( ( rule__CampusTwin__CoursesAssignment_3_1 ) )
                    // InternalClassroomDsl.g:676:3: ( rule__CampusTwin__CoursesAssignment_3_1 )
                    {
                     before(grammarAccess.getCampusTwinAccess().getCoursesAssignment_3_1()); 
                    // InternalClassroomDsl.g:677:3: ( rule__CampusTwin__CoursesAssignment_3_1 )
                    // InternalClassroomDsl.g:677:4: rule__CampusTwin__CoursesAssignment_3_1
                    {
                    pushFollow(FOLLOW_2);
                    rule__CampusTwin__CoursesAssignment_3_1();

                    state._fsp--;


                    }

                     after(grammarAccess.getCampusTwinAccess().getCoursesAssignment_3_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:681:2: ( ( rule__CampusTwin__RulesAssignment_3_2 ) )
                    {
                    // InternalClassroomDsl.g:681:2: ( ( rule__CampusTwin__RulesAssignment_3_2 ) )
                    // InternalClassroomDsl.g:682:3: ( rule__CampusTwin__RulesAssignment_3_2 )
                    {
                     before(grammarAccess.getCampusTwinAccess().getRulesAssignment_3_2()); 
                    // InternalClassroomDsl.g:683:3: ( rule__CampusTwin__RulesAssignment_3_2 )
                    // InternalClassroomDsl.g:683:4: rule__CampusTwin__RulesAssignment_3_2
                    {
                    pushFollow(FOLLOW_2);
                    rule__CampusTwin__RulesAssignment_3_2();

                    state._fsp--;


                    }

                     after(grammarAccess.getCampusTwinAccess().getRulesAssignment_3_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:687:2: ( ( rule__CampusTwin__SimulationsAssignment_3_3 ) )
                    {
                    // InternalClassroomDsl.g:687:2: ( ( rule__CampusTwin__SimulationsAssignment_3_3 ) )
                    // InternalClassroomDsl.g:688:3: ( rule__CampusTwin__SimulationsAssignment_3_3 )
                    {
                     before(grammarAccess.getCampusTwinAccess().getSimulationsAssignment_3_3()); 
                    // InternalClassroomDsl.g:689:3: ( rule__CampusTwin__SimulationsAssignment_3_3 )
                    // InternalClassroomDsl.g:689:4: rule__CampusTwin__SimulationsAssignment_3_3
                    {
                    pushFollow(FOLLOW_2);
                    rule__CampusTwin__SimulationsAssignment_3_3();

                    state._fsp--;


                    }

                     after(grammarAccess.getCampusTwinAccess().getSimulationsAssignment_3_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Alternatives_3"


    // $ANTLR start "rule__Classroom__Alternatives_8"
    // InternalClassroomDsl.g:697:1: rule__Classroom__Alternatives_8 : ( ( ( rule__Classroom__EquipmentAssignment_8_0 ) ) | ( ( rule__Classroom__SensorsAssignment_8_1 ) ) );
    public final void rule__Classroom__Alternatives_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:701:1: ( ( ( rule__Classroom__EquipmentAssignment_8_0 ) ) | ( ( rule__Classroom__SensorsAssignment_8_1 ) ) )
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==39||(LA2_0>=41 && LA2_0<=42)) ) {
                alt2=1;
            }
            else if ( (LA2_0==44) ) {
                alt2=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }
            switch (alt2) {
                case 1 :
                    // InternalClassroomDsl.g:702:2: ( ( rule__Classroom__EquipmentAssignment_8_0 ) )
                    {
                    // InternalClassroomDsl.g:702:2: ( ( rule__Classroom__EquipmentAssignment_8_0 ) )
                    // InternalClassroomDsl.g:703:3: ( rule__Classroom__EquipmentAssignment_8_0 )
                    {
                     before(grammarAccess.getClassroomAccess().getEquipmentAssignment_8_0()); 
                    // InternalClassroomDsl.g:704:3: ( rule__Classroom__EquipmentAssignment_8_0 )
                    // InternalClassroomDsl.g:704:4: rule__Classroom__EquipmentAssignment_8_0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Classroom__EquipmentAssignment_8_0();

                    state._fsp--;


                    }

                     after(grammarAccess.getClassroomAccess().getEquipmentAssignment_8_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:708:2: ( ( rule__Classroom__SensorsAssignment_8_1 ) )
                    {
                    // InternalClassroomDsl.g:708:2: ( ( rule__Classroom__SensorsAssignment_8_1 ) )
                    // InternalClassroomDsl.g:709:3: ( rule__Classroom__SensorsAssignment_8_1 )
                    {
                     before(grammarAccess.getClassroomAccess().getSensorsAssignment_8_1()); 
                    // InternalClassroomDsl.g:710:3: ( rule__Classroom__SensorsAssignment_8_1 )
                    // InternalClassroomDsl.g:710:4: rule__Classroom__SensorsAssignment_8_1
                    {
                    pushFollow(FOLLOW_2);
                    rule__Classroom__SensorsAssignment_8_1();

                    state._fsp--;


                    }

                     after(grammarAccess.getClassroomAccess().getSensorsAssignment_8_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Alternatives_8"


    // $ANTLR start "rule__Equipment__Alternatives"
    // InternalClassroomDsl.g:718:1: rule__Equipment__Alternatives : ( ( ruleProjector ) | ( ruleLight ) | ( ruleHVAC ) );
    public final void rule__Equipment__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:722:1: ( ( ruleProjector ) | ( ruleLight ) | ( ruleHVAC ) )
            int alt3=3;
            switch ( input.LA(1) ) {
            case 39:
                {
                alt3=1;
                }
                break;
            case 41:
                {
                alt3=2;
                }
                break;
            case 42:
                {
                alt3=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }

            switch (alt3) {
                case 1 :
                    // InternalClassroomDsl.g:723:2: ( ruleProjector )
                    {
                    // InternalClassroomDsl.g:723:2: ( ruleProjector )
                    // InternalClassroomDsl.g:724:3: ruleProjector
                    {
                     before(grammarAccess.getEquipmentAccess().getProjectorParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleProjector();

                    state._fsp--;

                     after(grammarAccess.getEquipmentAccess().getProjectorParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:729:2: ( ruleLight )
                    {
                    // InternalClassroomDsl.g:729:2: ( ruleLight )
                    // InternalClassroomDsl.g:730:3: ruleLight
                    {
                     before(grammarAccess.getEquipmentAccess().getLightParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleLight();

                    state._fsp--;

                     after(grammarAccess.getEquipmentAccess().getLightParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:735:2: ( ruleHVAC )
                    {
                    // InternalClassroomDsl.g:735:2: ( ruleHVAC )
                    // InternalClassroomDsl.g:736:3: ruleHVAC
                    {
                     before(grammarAccess.getEquipmentAccess().getHVACParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleHVAC();

                    state._fsp--;

                     after(grammarAccess.getEquipmentAccess().getHVACParserRuleCall_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Equipment__Alternatives"


    // $ANTLR start "rule__Action__Alternatives"
    // InternalClassroomDsl.g:745:1: rule__Action__Alternatives : ( ( rulePowerAction ) | ( ruleSetHvacModeAction ) | ( ruleNotifyAction ) );
    public final void rule__Action__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:749:1: ( ( rulePowerAction ) | ( ruleSetHvacModeAction ) | ( ruleNotifyAction ) )
            int alt4=3;
            switch ( input.LA(1) ) {
            case 59:
                {
                alt4=1;
                }
                break;
            case 60:
                {
                alt4=2;
                }
                break;
            case 61:
                {
                alt4=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }

            switch (alt4) {
                case 1 :
                    // InternalClassroomDsl.g:750:2: ( rulePowerAction )
                    {
                    // InternalClassroomDsl.g:750:2: ( rulePowerAction )
                    // InternalClassroomDsl.g:751:3: rulePowerAction
                    {
                     before(grammarAccess.getActionAccess().getPowerActionParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    rulePowerAction();

                    state._fsp--;

                     after(grammarAccess.getActionAccess().getPowerActionParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:756:2: ( ruleSetHvacModeAction )
                    {
                    // InternalClassroomDsl.g:756:2: ( ruleSetHvacModeAction )
                    // InternalClassroomDsl.g:757:3: ruleSetHvacModeAction
                    {
                     before(grammarAccess.getActionAccess().getSetHvacModeActionParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleSetHvacModeAction();

                    state._fsp--;

                     after(grammarAccess.getActionAccess().getSetHvacModeActionParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:762:2: ( ruleNotifyAction )
                    {
                    // InternalClassroomDsl.g:762:2: ( ruleNotifyAction )
                    // InternalClassroomDsl.g:763:3: ruleNotifyAction
                    {
                     before(grammarAccess.getActionAccess().getNotifyActionParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleNotifyAction();

                    state._fsp--;

                     after(grammarAccess.getActionAccess().getNotifyActionParserRuleCall_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Action__Alternatives"


    // $ANTLR start "rule__CodeId__Alternatives_1_1"
    // InternalClassroomDsl.g:772:1: rule__CodeId__Alternatives_1_1 : ( ( RULE_ID ) | ( RULE_INT ) );
    public final void rule__CodeId__Alternatives_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:776:1: ( ( RULE_ID ) | ( RULE_INT ) )
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==RULE_ID) ) {
                alt5=1;
            }
            else if ( (LA5_0==RULE_INT) ) {
                alt5=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }
            switch (alt5) {
                case 1 :
                    // InternalClassroomDsl.g:777:2: ( RULE_ID )
                    {
                    // InternalClassroomDsl.g:777:2: ( RULE_ID )
                    // InternalClassroomDsl.g:778:3: RULE_ID
                    {
                     before(grammarAccess.getCodeIdAccess().getIDTerminalRuleCall_1_1_0()); 
                    match(input,RULE_ID,FOLLOW_2); 
                     after(grammarAccess.getCodeIdAccess().getIDTerminalRuleCall_1_1_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:783:2: ( RULE_INT )
                    {
                    // InternalClassroomDsl.g:783:2: ( RULE_INT )
                    // InternalClassroomDsl.g:784:3: RULE_INT
                    {
                     before(grammarAccess.getCodeIdAccess().getINTTerminalRuleCall_1_1_1()); 
                    match(input,RULE_INT,FOLLOW_2); 
                     after(grammarAccess.getCodeIdAccess().getINTTerminalRuleCall_1_1_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CodeId__Alternatives_1_1"


    // $ANTLR start "rule__OperationalState__Alternatives"
    // InternalClassroomDsl.g:793:1: rule__OperationalState__Alternatives : ( ( ( 'ACTIVE' ) ) | ( ( 'INACTIVE' ) ) );
    public final void rule__OperationalState__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:797:1: ( ( ( 'ACTIVE' ) ) | ( ( 'INACTIVE' ) ) )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==11) ) {
                alt6=1;
            }
            else if ( (LA6_0==12) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalClassroomDsl.g:798:2: ( ( 'ACTIVE' ) )
                    {
                    // InternalClassroomDsl.g:798:2: ( ( 'ACTIVE' ) )
                    // InternalClassroomDsl.g:799:3: ( 'ACTIVE' )
                    {
                     before(grammarAccess.getOperationalStateAccess().getACTIVEEnumLiteralDeclaration_0()); 
                    // InternalClassroomDsl.g:800:3: ( 'ACTIVE' )
                    // InternalClassroomDsl.g:800:4: 'ACTIVE'
                    {
                    match(input,11,FOLLOW_2); 

                    }

                     after(grammarAccess.getOperationalStateAccess().getACTIVEEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:804:2: ( ( 'INACTIVE' ) )
                    {
                    // InternalClassroomDsl.g:804:2: ( ( 'INACTIVE' ) )
                    // InternalClassroomDsl.g:805:3: ( 'INACTIVE' )
                    {
                     before(grammarAccess.getOperationalStateAccess().getINACTIVEEnumLiteralDeclaration_1()); 
                    // InternalClassroomDsl.g:806:3: ( 'INACTIVE' )
                    // InternalClassroomDsl.g:806:4: 'INACTIVE'
                    {
                    match(input,12,FOLLOW_2); 

                    }

                     after(grammarAccess.getOperationalStateAccess().getINACTIVEEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OperationalState__Alternatives"


    // $ANTLR start "rule__SensorType__Alternatives"
    // InternalClassroomDsl.g:814:1: rule__SensorType__Alternatives : ( ( ( 'OCCUPANCY' ) ) | ( ( 'TEMPERATURE' ) ) | ( ( 'ILLUMINANCE' ) ) );
    public final void rule__SensorType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:818:1: ( ( ( 'OCCUPANCY' ) ) | ( ( 'TEMPERATURE' ) ) | ( ( 'ILLUMINANCE' ) ) )
            int alt7=3;
            switch ( input.LA(1) ) {
            case 13:
                {
                alt7=1;
                }
                break;
            case 14:
                {
                alt7=2;
                }
                break;
            case 15:
                {
                alt7=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }

            switch (alt7) {
                case 1 :
                    // InternalClassroomDsl.g:819:2: ( ( 'OCCUPANCY' ) )
                    {
                    // InternalClassroomDsl.g:819:2: ( ( 'OCCUPANCY' ) )
                    // InternalClassroomDsl.g:820:3: ( 'OCCUPANCY' )
                    {
                     before(grammarAccess.getSensorTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0()); 
                    // InternalClassroomDsl.g:821:3: ( 'OCCUPANCY' )
                    // InternalClassroomDsl.g:821:4: 'OCCUPANCY'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getSensorTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:825:2: ( ( 'TEMPERATURE' ) )
                    {
                    // InternalClassroomDsl.g:825:2: ( ( 'TEMPERATURE' ) )
                    // InternalClassroomDsl.g:826:3: ( 'TEMPERATURE' )
                    {
                     before(grammarAccess.getSensorTypeAccess().getTEMPERATUREEnumLiteralDeclaration_1()); 
                    // InternalClassroomDsl.g:827:3: ( 'TEMPERATURE' )
                    // InternalClassroomDsl.g:827:4: 'TEMPERATURE'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getSensorTypeAccess().getTEMPERATUREEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:831:2: ( ( 'ILLUMINANCE' ) )
                    {
                    // InternalClassroomDsl.g:831:2: ( ( 'ILLUMINANCE' ) )
                    // InternalClassroomDsl.g:832:3: ( 'ILLUMINANCE' )
                    {
                     before(grammarAccess.getSensorTypeAccess().getILLUMINANCEEnumLiteralDeclaration_2()); 
                    // InternalClassroomDsl.g:833:3: ( 'ILLUMINANCE' )
                    // InternalClassroomDsl.g:833:4: 'ILLUMINANCE'
                    {
                    match(input,15,FOLLOW_2); 

                    }

                     after(grammarAccess.getSensorTypeAccess().getILLUMINANCEEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SensorType__Alternatives"


    // $ANTLR start "rule__MetricType__Alternatives"
    // InternalClassroomDsl.g:841:1: rule__MetricType__Alternatives : ( ( ( 'OCCUPANCY' ) ) | ( ( 'OCCUPANCY_PERCENT' ) ) | ( ( 'TEMPERATURE' ) ) | ( ( 'ILLUMINANCE' ) ) );
    public final void rule__MetricType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:845:1: ( ( ( 'OCCUPANCY' ) ) | ( ( 'OCCUPANCY_PERCENT' ) ) | ( ( 'TEMPERATURE' ) ) | ( ( 'ILLUMINANCE' ) ) )
            int alt8=4;
            switch ( input.LA(1) ) {
            case 13:
                {
                alt8=1;
                }
                break;
            case 16:
                {
                alt8=2;
                }
                break;
            case 14:
                {
                alt8=3;
                }
                break;
            case 15:
                {
                alt8=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }

            switch (alt8) {
                case 1 :
                    // InternalClassroomDsl.g:846:2: ( ( 'OCCUPANCY' ) )
                    {
                    // InternalClassroomDsl.g:846:2: ( ( 'OCCUPANCY' ) )
                    // InternalClassroomDsl.g:847:3: ( 'OCCUPANCY' )
                    {
                     before(grammarAccess.getMetricTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0()); 
                    // InternalClassroomDsl.g:848:3: ( 'OCCUPANCY' )
                    // InternalClassroomDsl.g:848:4: 'OCCUPANCY'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getMetricTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:852:2: ( ( 'OCCUPANCY_PERCENT' ) )
                    {
                    // InternalClassroomDsl.g:852:2: ( ( 'OCCUPANCY_PERCENT' ) )
                    // InternalClassroomDsl.g:853:3: ( 'OCCUPANCY_PERCENT' )
                    {
                     before(grammarAccess.getMetricTypeAccess().getOCCUPANCY_PERCENTEnumLiteralDeclaration_1()); 
                    // InternalClassroomDsl.g:854:3: ( 'OCCUPANCY_PERCENT' )
                    // InternalClassroomDsl.g:854:4: 'OCCUPANCY_PERCENT'
                    {
                    match(input,16,FOLLOW_2); 

                    }

                     after(grammarAccess.getMetricTypeAccess().getOCCUPANCY_PERCENTEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:858:2: ( ( 'TEMPERATURE' ) )
                    {
                    // InternalClassroomDsl.g:858:2: ( ( 'TEMPERATURE' ) )
                    // InternalClassroomDsl.g:859:3: ( 'TEMPERATURE' )
                    {
                     before(grammarAccess.getMetricTypeAccess().getTEMPERATUREEnumLiteralDeclaration_2()); 
                    // InternalClassroomDsl.g:860:3: ( 'TEMPERATURE' )
                    // InternalClassroomDsl.g:860:4: 'TEMPERATURE'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getMetricTypeAccess().getTEMPERATUREEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:864:2: ( ( 'ILLUMINANCE' ) )
                    {
                    // InternalClassroomDsl.g:864:2: ( ( 'ILLUMINANCE' ) )
                    // InternalClassroomDsl.g:865:3: ( 'ILLUMINANCE' )
                    {
                     before(grammarAccess.getMetricTypeAccess().getILLUMINANCEEnumLiteralDeclaration_3()); 
                    // InternalClassroomDsl.g:866:3: ( 'ILLUMINANCE' )
                    // InternalClassroomDsl.g:866:4: 'ILLUMINANCE'
                    {
                    match(input,15,FOLLOW_2); 

                    }

                     after(grammarAccess.getMetricTypeAccess().getILLUMINANCEEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__MetricType__Alternatives"


    // $ANTLR start "rule__DayOfWeek__Alternatives"
    // InternalClassroomDsl.g:874:1: rule__DayOfWeek__Alternatives : ( ( ( 'MONDAY' ) ) | ( ( 'TUESDAY' ) ) | ( ( 'WEDNESDAY' ) ) | ( ( 'THURSDAY' ) ) | ( ( 'FRIDAY' ) ) | ( ( 'SATURDAY' ) ) | ( ( 'SUNDAY' ) ) );
    public final void rule__DayOfWeek__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:878:1: ( ( ( 'MONDAY' ) ) | ( ( 'TUESDAY' ) ) | ( ( 'WEDNESDAY' ) ) | ( ( 'THURSDAY' ) ) | ( ( 'FRIDAY' ) ) | ( ( 'SATURDAY' ) ) | ( ( 'SUNDAY' ) ) )
            int alt9=7;
            switch ( input.LA(1) ) {
            case 17:
                {
                alt9=1;
                }
                break;
            case 18:
                {
                alt9=2;
                }
                break;
            case 19:
                {
                alt9=3;
                }
                break;
            case 20:
                {
                alt9=4;
                }
                break;
            case 21:
                {
                alt9=5;
                }
                break;
            case 22:
                {
                alt9=6;
                }
                break;
            case 23:
                {
                alt9=7;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }

            switch (alt9) {
                case 1 :
                    // InternalClassroomDsl.g:879:2: ( ( 'MONDAY' ) )
                    {
                    // InternalClassroomDsl.g:879:2: ( ( 'MONDAY' ) )
                    // InternalClassroomDsl.g:880:3: ( 'MONDAY' )
                    {
                     before(grammarAccess.getDayOfWeekAccess().getMONDAYEnumLiteralDeclaration_0()); 
                    // InternalClassroomDsl.g:881:3: ( 'MONDAY' )
                    // InternalClassroomDsl.g:881:4: 'MONDAY'
                    {
                    match(input,17,FOLLOW_2); 

                    }

                     after(grammarAccess.getDayOfWeekAccess().getMONDAYEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:885:2: ( ( 'TUESDAY' ) )
                    {
                    // InternalClassroomDsl.g:885:2: ( ( 'TUESDAY' ) )
                    // InternalClassroomDsl.g:886:3: ( 'TUESDAY' )
                    {
                     before(grammarAccess.getDayOfWeekAccess().getTUESDAYEnumLiteralDeclaration_1()); 
                    // InternalClassroomDsl.g:887:3: ( 'TUESDAY' )
                    // InternalClassroomDsl.g:887:4: 'TUESDAY'
                    {
                    match(input,18,FOLLOW_2); 

                    }

                     after(grammarAccess.getDayOfWeekAccess().getTUESDAYEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:891:2: ( ( 'WEDNESDAY' ) )
                    {
                    // InternalClassroomDsl.g:891:2: ( ( 'WEDNESDAY' ) )
                    // InternalClassroomDsl.g:892:3: ( 'WEDNESDAY' )
                    {
                     before(grammarAccess.getDayOfWeekAccess().getWEDNESDAYEnumLiteralDeclaration_2()); 
                    // InternalClassroomDsl.g:893:3: ( 'WEDNESDAY' )
                    // InternalClassroomDsl.g:893:4: 'WEDNESDAY'
                    {
                    match(input,19,FOLLOW_2); 

                    }

                     after(grammarAccess.getDayOfWeekAccess().getWEDNESDAYEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:897:2: ( ( 'THURSDAY' ) )
                    {
                    // InternalClassroomDsl.g:897:2: ( ( 'THURSDAY' ) )
                    // InternalClassroomDsl.g:898:3: ( 'THURSDAY' )
                    {
                     before(grammarAccess.getDayOfWeekAccess().getTHURSDAYEnumLiteralDeclaration_3()); 
                    // InternalClassroomDsl.g:899:3: ( 'THURSDAY' )
                    // InternalClassroomDsl.g:899:4: 'THURSDAY'
                    {
                    match(input,20,FOLLOW_2); 

                    }

                     after(grammarAccess.getDayOfWeekAccess().getTHURSDAYEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalClassroomDsl.g:903:2: ( ( 'FRIDAY' ) )
                    {
                    // InternalClassroomDsl.g:903:2: ( ( 'FRIDAY' ) )
                    // InternalClassroomDsl.g:904:3: ( 'FRIDAY' )
                    {
                     before(grammarAccess.getDayOfWeekAccess().getFRIDAYEnumLiteralDeclaration_4()); 
                    // InternalClassroomDsl.g:905:3: ( 'FRIDAY' )
                    // InternalClassroomDsl.g:905:4: 'FRIDAY'
                    {
                    match(input,21,FOLLOW_2); 

                    }

                     after(grammarAccess.getDayOfWeekAccess().getFRIDAYEnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalClassroomDsl.g:909:2: ( ( 'SATURDAY' ) )
                    {
                    // InternalClassroomDsl.g:909:2: ( ( 'SATURDAY' ) )
                    // InternalClassroomDsl.g:910:3: ( 'SATURDAY' )
                    {
                     before(grammarAccess.getDayOfWeekAccess().getSATURDAYEnumLiteralDeclaration_5()); 
                    // InternalClassroomDsl.g:911:3: ( 'SATURDAY' )
                    // InternalClassroomDsl.g:911:4: 'SATURDAY'
                    {
                    match(input,22,FOLLOW_2); 

                    }

                     after(grammarAccess.getDayOfWeekAccess().getSATURDAYEnumLiteralDeclaration_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalClassroomDsl.g:915:2: ( ( 'SUNDAY' ) )
                    {
                    // InternalClassroomDsl.g:915:2: ( ( 'SUNDAY' ) )
                    // InternalClassroomDsl.g:916:3: ( 'SUNDAY' )
                    {
                     before(grammarAccess.getDayOfWeekAccess().getSUNDAYEnumLiteralDeclaration_6()); 
                    // InternalClassroomDsl.g:917:3: ( 'SUNDAY' )
                    // InternalClassroomDsl.g:917:4: 'SUNDAY'
                    {
                    match(input,23,FOLLOW_2); 

                    }

                     after(grammarAccess.getDayOfWeekAccess().getSUNDAYEnumLiteralDeclaration_6()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DayOfWeek__Alternatives"


    // $ANTLR start "rule__HvacMode__Alternatives"
    // InternalClassroomDsl.g:925:1: rule__HvacMode__Alternatives : ( ( ( 'OFF' ) ) | ( ( 'HEATING' ) ) | ( ( 'COOLING' ) ) | ( ( 'AUTOMATIC' ) ) );
    public final void rule__HvacMode__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:929:1: ( ( ( 'OFF' ) ) | ( ( 'HEATING' ) ) | ( ( 'COOLING' ) ) | ( ( 'AUTOMATIC' ) ) )
            int alt10=4;
            switch ( input.LA(1) ) {
            case 24:
                {
                alt10=1;
                }
                break;
            case 25:
                {
                alt10=2;
                }
                break;
            case 26:
                {
                alt10=3;
                }
                break;
            case 27:
                {
                alt10=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }

            switch (alt10) {
                case 1 :
                    // InternalClassroomDsl.g:930:2: ( ( 'OFF' ) )
                    {
                    // InternalClassroomDsl.g:930:2: ( ( 'OFF' ) )
                    // InternalClassroomDsl.g:931:3: ( 'OFF' )
                    {
                     before(grammarAccess.getHvacModeAccess().getOFFEnumLiteralDeclaration_0()); 
                    // InternalClassroomDsl.g:932:3: ( 'OFF' )
                    // InternalClassroomDsl.g:932:4: 'OFF'
                    {
                    match(input,24,FOLLOW_2); 

                    }

                     after(grammarAccess.getHvacModeAccess().getOFFEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:936:2: ( ( 'HEATING' ) )
                    {
                    // InternalClassroomDsl.g:936:2: ( ( 'HEATING' ) )
                    // InternalClassroomDsl.g:937:3: ( 'HEATING' )
                    {
                     before(grammarAccess.getHvacModeAccess().getHEATINGEnumLiteralDeclaration_1()); 
                    // InternalClassroomDsl.g:938:3: ( 'HEATING' )
                    // InternalClassroomDsl.g:938:4: 'HEATING'
                    {
                    match(input,25,FOLLOW_2); 

                    }

                     after(grammarAccess.getHvacModeAccess().getHEATINGEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:942:2: ( ( 'COOLING' ) )
                    {
                    // InternalClassroomDsl.g:942:2: ( ( 'COOLING' ) )
                    // InternalClassroomDsl.g:943:3: ( 'COOLING' )
                    {
                     before(grammarAccess.getHvacModeAccess().getCOOLINGEnumLiteralDeclaration_2()); 
                    // InternalClassroomDsl.g:944:3: ( 'COOLING' )
                    // InternalClassroomDsl.g:944:4: 'COOLING'
                    {
                    match(input,26,FOLLOW_2); 

                    }

                     after(grammarAccess.getHvacModeAccess().getCOOLINGEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:948:2: ( ( 'AUTOMATIC' ) )
                    {
                    // InternalClassroomDsl.g:948:2: ( ( 'AUTOMATIC' ) )
                    // InternalClassroomDsl.g:949:3: ( 'AUTOMATIC' )
                    {
                     before(grammarAccess.getHvacModeAccess().getAUTOMATICEnumLiteralDeclaration_3()); 
                    // InternalClassroomDsl.g:950:3: ( 'AUTOMATIC' )
                    // InternalClassroomDsl.g:950:4: 'AUTOMATIC'
                    {
                    match(input,27,FOLLOW_2); 

                    }

                     after(grammarAccess.getHvacModeAccess().getAUTOMATICEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HvacMode__Alternatives"


    // $ANTLR start "rule__ComparisonOp__Alternatives"
    // InternalClassroomDsl.g:958:1: rule__ComparisonOp__Alternatives : ( ( ( '==' ) ) | ( ( '>' ) ) | ( ( '<' ) ) );
    public final void rule__ComparisonOp__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:962:1: ( ( ( '==' ) ) | ( ( '>' ) ) | ( ( '<' ) ) )
            int alt11=3;
            switch ( input.LA(1) ) {
            case 28:
                {
                alt11=1;
                }
                break;
            case 29:
                {
                alt11=2;
                }
                break;
            case 30:
                {
                alt11=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }

            switch (alt11) {
                case 1 :
                    // InternalClassroomDsl.g:963:2: ( ( '==' ) )
                    {
                    // InternalClassroomDsl.g:963:2: ( ( '==' ) )
                    // InternalClassroomDsl.g:964:3: ( '==' )
                    {
                     before(grammarAccess.getComparisonOpAccess().getEQUALSEnumLiteralDeclaration_0()); 
                    // InternalClassroomDsl.g:965:3: ( '==' )
                    // InternalClassroomDsl.g:965:4: '=='
                    {
                    match(input,28,FOLLOW_2); 

                    }

                     after(grammarAccess.getComparisonOpAccess().getEQUALSEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:969:2: ( ( '>' ) )
                    {
                    // InternalClassroomDsl.g:969:2: ( ( '>' ) )
                    // InternalClassroomDsl.g:970:3: ( '>' )
                    {
                     before(grammarAccess.getComparisonOpAccess().getGREATER_THANEnumLiteralDeclaration_1()); 
                    // InternalClassroomDsl.g:971:3: ( '>' )
                    // InternalClassroomDsl.g:971:4: '>'
                    {
                    match(input,29,FOLLOW_2); 

                    }

                     after(grammarAccess.getComparisonOpAccess().getGREATER_THANEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:975:2: ( ( '<' ) )
                    {
                    // InternalClassroomDsl.g:975:2: ( ( '<' ) )
                    // InternalClassroomDsl.g:976:3: ( '<' )
                    {
                     before(grammarAccess.getComparisonOpAccess().getLESS_THANEnumLiteralDeclaration_2()); 
                    // InternalClassroomDsl.g:977:3: ( '<' )
                    // InternalClassroomDsl.g:977:4: '<'
                    {
                    match(input,30,FOLLOW_2); 

                    }

                     after(grammarAccess.getComparisonOpAccess().getLESS_THANEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ComparisonOp__Alternatives"


    // $ANTLR start "rule__PowerCommand__Alternatives"
    // InternalClassroomDsl.g:985:1: rule__PowerCommand__Alternatives : ( ( ( 'TURN_ON' ) ) | ( ( 'TURN_OFF' ) ) );
    public final void rule__PowerCommand__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:989:1: ( ( ( 'TURN_ON' ) ) | ( ( 'TURN_OFF' ) ) )
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==31) ) {
                alt12=1;
            }
            else if ( (LA12_0==32) ) {
                alt12=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // InternalClassroomDsl.g:990:2: ( ( 'TURN_ON' ) )
                    {
                    // InternalClassroomDsl.g:990:2: ( ( 'TURN_ON' ) )
                    // InternalClassroomDsl.g:991:3: ( 'TURN_ON' )
                    {
                     before(grammarAccess.getPowerCommandAccess().getTURN_ONEnumLiteralDeclaration_0()); 
                    // InternalClassroomDsl.g:992:3: ( 'TURN_ON' )
                    // InternalClassroomDsl.g:992:4: 'TURN_ON'
                    {
                    match(input,31,FOLLOW_2); 

                    }

                     after(grammarAccess.getPowerCommandAccess().getTURN_ONEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:996:2: ( ( 'TURN_OFF' ) )
                    {
                    // InternalClassroomDsl.g:996:2: ( ( 'TURN_OFF' ) )
                    // InternalClassroomDsl.g:997:3: ( 'TURN_OFF' )
                    {
                     before(grammarAccess.getPowerCommandAccess().getTURN_OFFEnumLiteralDeclaration_1()); 
                    // InternalClassroomDsl.g:998:3: ( 'TURN_OFF' )
                    // InternalClassroomDsl.g:998:4: 'TURN_OFF'
                    {
                    match(input,32,FOLLOW_2); 

                    }

                     after(grammarAccess.getPowerCommandAccess().getTURN_OFFEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PowerCommand__Alternatives"


    // $ANTLR start "rule__CampusTwin__Group__0"
    // InternalClassroomDsl.g:1006:1: rule__CampusTwin__Group__0 : rule__CampusTwin__Group__0__Impl rule__CampusTwin__Group__1 ;
    public final void rule__CampusTwin__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1010:1: ( rule__CampusTwin__Group__0__Impl rule__CampusTwin__Group__1 )
            // InternalClassroomDsl.g:1011:2: rule__CampusTwin__Group__0__Impl rule__CampusTwin__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__CampusTwin__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CampusTwin__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__0"


    // $ANTLR start "rule__CampusTwin__Group__0__Impl"
    // InternalClassroomDsl.g:1018:1: rule__CampusTwin__Group__0__Impl : ( 'campus' ) ;
    public final void rule__CampusTwin__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1022:1: ( ( 'campus' ) )
            // InternalClassroomDsl.g:1023:1: ( 'campus' )
            {
            // InternalClassroomDsl.g:1023:1: ( 'campus' )
            // InternalClassroomDsl.g:1024:2: 'campus'
            {
             before(grammarAccess.getCampusTwinAccess().getCampusKeyword_0()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getCampusTwinAccess().getCampusKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__0__Impl"


    // $ANTLR start "rule__CampusTwin__Group__1"
    // InternalClassroomDsl.g:1033:1: rule__CampusTwin__Group__1 : rule__CampusTwin__Group__1__Impl rule__CampusTwin__Group__2 ;
    public final void rule__CampusTwin__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1037:1: ( rule__CampusTwin__Group__1__Impl rule__CampusTwin__Group__2 )
            // InternalClassroomDsl.g:1038:2: rule__CampusTwin__Group__1__Impl rule__CampusTwin__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__CampusTwin__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CampusTwin__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__1"


    // $ANTLR start "rule__CampusTwin__Group__1__Impl"
    // InternalClassroomDsl.g:1045:1: rule__CampusTwin__Group__1__Impl : ( ( rule__CampusTwin__NameAssignment_1 ) ) ;
    public final void rule__CampusTwin__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1049:1: ( ( ( rule__CampusTwin__NameAssignment_1 ) ) )
            // InternalClassroomDsl.g:1050:1: ( ( rule__CampusTwin__NameAssignment_1 ) )
            {
            // InternalClassroomDsl.g:1050:1: ( ( rule__CampusTwin__NameAssignment_1 ) )
            // InternalClassroomDsl.g:1051:2: ( rule__CampusTwin__NameAssignment_1 )
            {
             before(grammarAccess.getCampusTwinAccess().getNameAssignment_1()); 
            // InternalClassroomDsl.g:1052:2: ( rule__CampusTwin__NameAssignment_1 )
            // InternalClassroomDsl.g:1052:3: rule__CampusTwin__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__CampusTwin__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCampusTwinAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__1__Impl"


    // $ANTLR start "rule__CampusTwin__Group__2"
    // InternalClassroomDsl.g:1060:1: rule__CampusTwin__Group__2 : rule__CampusTwin__Group__2__Impl rule__CampusTwin__Group__3 ;
    public final void rule__CampusTwin__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1064:1: ( rule__CampusTwin__Group__2__Impl rule__CampusTwin__Group__3 )
            // InternalClassroomDsl.g:1065:2: rule__CampusTwin__Group__2__Impl rule__CampusTwin__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__CampusTwin__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CampusTwin__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__2"


    // $ANTLR start "rule__CampusTwin__Group__2__Impl"
    // InternalClassroomDsl.g:1072:1: rule__CampusTwin__Group__2__Impl : ( '{' ) ;
    public final void rule__CampusTwin__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1076:1: ( ( '{' ) )
            // InternalClassroomDsl.g:1077:1: ( '{' )
            {
            // InternalClassroomDsl.g:1077:1: ( '{' )
            // InternalClassroomDsl.g:1078:2: '{'
            {
             before(grammarAccess.getCampusTwinAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getCampusTwinAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__2__Impl"


    // $ANTLR start "rule__CampusTwin__Group__3"
    // InternalClassroomDsl.g:1087:1: rule__CampusTwin__Group__3 : rule__CampusTwin__Group__3__Impl rule__CampusTwin__Group__4 ;
    public final void rule__CampusTwin__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1091:1: ( rule__CampusTwin__Group__3__Impl rule__CampusTwin__Group__4 )
            // InternalClassroomDsl.g:1092:2: rule__CampusTwin__Group__3__Impl rule__CampusTwin__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__CampusTwin__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CampusTwin__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__3"


    // $ANTLR start "rule__CampusTwin__Group__3__Impl"
    // InternalClassroomDsl.g:1099:1: rule__CampusTwin__Group__3__Impl : ( ( rule__CampusTwin__Alternatives_3 )* ) ;
    public final void rule__CampusTwin__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1103:1: ( ( ( rule__CampusTwin__Alternatives_3 )* ) )
            // InternalClassroomDsl.g:1104:1: ( ( rule__CampusTwin__Alternatives_3 )* )
            {
            // InternalClassroomDsl.g:1104:1: ( ( rule__CampusTwin__Alternatives_3 )* )
            // InternalClassroomDsl.g:1105:2: ( rule__CampusTwin__Alternatives_3 )*
            {
             before(grammarAccess.getCampusTwinAccess().getAlternatives_3()); 
            // InternalClassroomDsl.g:1106:2: ( rule__CampusTwin__Alternatives_3 )*
            loop13:
            do {
                int alt13=2;
                int LA13_0 = input.LA(1);

                if ( (LA13_0==36||LA13_0==48||LA13_0==54||LA13_0==62) ) {
                    alt13=1;
                }


                switch (alt13) {
            	case 1 :
            	    // InternalClassroomDsl.g:1106:3: rule__CampusTwin__Alternatives_3
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__CampusTwin__Alternatives_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop13;
                }
            } while (true);

             after(grammarAccess.getCampusTwinAccess().getAlternatives_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__3__Impl"


    // $ANTLR start "rule__CampusTwin__Group__4"
    // InternalClassroomDsl.g:1114:1: rule__CampusTwin__Group__4 : rule__CampusTwin__Group__4__Impl ;
    public final void rule__CampusTwin__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1118:1: ( rule__CampusTwin__Group__4__Impl )
            // InternalClassroomDsl.g:1119:2: rule__CampusTwin__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CampusTwin__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__4"


    // $ANTLR start "rule__CampusTwin__Group__4__Impl"
    // InternalClassroomDsl.g:1125:1: rule__CampusTwin__Group__4__Impl : ( '}' ) ;
    public final void rule__CampusTwin__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1129:1: ( ( '}' ) )
            // InternalClassroomDsl.g:1130:1: ( '}' )
            {
            // InternalClassroomDsl.g:1130:1: ( '}' )
            // InternalClassroomDsl.g:1131:2: '}'
            {
             before(grammarAccess.getCampusTwinAccess().getRightCurlyBracketKeyword_4()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getCampusTwinAccess().getRightCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__Group__4__Impl"


    // $ANTLR start "rule__Classroom__Group__0"
    // InternalClassroomDsl.g:1141:1: rule__Classroom__Group__0 : rule__Classroom__Group__0__Impl rule__Classroom__Group__1 ;
    public final void rule__Classroom__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1145:1: ( rule__Classroom__Group__0__Impl rule__Classroom__Group__1 )
            // InternalClassroomDsl.g:1146:2: rule__Classroom__Group__0__Impl rule__Classroom__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__Classroom__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Classroom__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__0"


    // $ANTLR start "rule__Classroom__Group__0__Impl"
    // InternalClassroomDsl.g:1153:1: rule__Classroom__Group__0__Impl : ( 'classroom' ) ;
    public final void rule__Classroom__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1157:1: ( ( 'classroom' ) )
            // InternalClassroomDsl.g:1158:1: ( 'classroom' )
            {
            // InternalClassroomDsl.g:1158:1: ( 'classroom' )
            // InternalClassroomDsl.g:1159:2: 'classroom'
            {
             before(grammarAccess.getClassroomAccess().getClassroomKeyword_0()); 
            match(input,36,FOLLOW_2); 
             after(grammarAccess.getClassroomAccess().getClassroomKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__0__Impl"


    // $ANTLR start "rule__Classroom__Group__1"
    // InternalClassroomDsl.g:1168:1: rule__Classroom__Group__1 : rule__Classroom__Group__1__Impl rule__Classroom__Group__2 ;
    public final void rule__Classroom__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1172:1: ( rule__Classroom__Group__1__Impl rule__Classroom__Group__2 )
            // InternalClassroomDsl.g:1173:2: rule__Classroom__Group__1__Impl rule__Classroom__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__Classroom__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Classroom__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__1"


    // $ANTLR start "rule__Classroom__Group__1__Impl"
    // InternalClassroomDsl.g:1180:1: rule__Classroom__Group__1__Impl : ( ( rule__Classroom__IdAssignment_1 ) ) ;
    public final void rule__Classroom__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1184:1: ( ( ( rule__Classroom__IdAssignment_1 ) ) )
            // InternalClassroomDsl.g:1185:1: ( ( rule__Classroom__IdAssignment_1 ) )
            {
            // InternalClassroomDsl.g:1185:1: ( ( rule__Classroom__IdAssignment_1 ) )
            // InternalClassroomDsl.g:1186:2: ( rule__Classroom__IdAssignment_1 )
            {
             before(grammarAccess.getClassroomAccess().getIdAssignment_1()); 
            // InternalClassroomDsl.g:1187:2: ( rule__Classroom__IdAssignment_1 )
            // InternalClassroomDsl.g:1187:3: rule__Classroom__IdAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Classroom__IdAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getClassroomAccess().getIdAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__1__Impl"


    // $ANTLR start "rule__Classroom__Group__2"
    // InternalClassroomDsl.g:1195:1: rule__Classroom__Group__2 : rule__Classroom__Group__2__Impl rule__Classroom__Group__3 ;
    public final void rule__Classroom__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1199:1: ( rule__Classroom__Group__2__Impl rule__Classroom__Group__3 )
            // InternalClassroomDsl.g:1200:2: rule__Classroom__Group__2__Impl rule__Classroom__Group__3
            {
            pushFollow(FOLLOW_8);
            rule__Classroom__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Classroom__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__2"


    // $ANTLR start "rule__Classroom__Group__2__Impl"
    // InternalClassroomDsl.g:1207:1: rule__Classroom__Group__2__Impl : ( ( rule__Classroom__NameAssignment_2 ) ) ;
    public final void rule__Classroom__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1211:1: ( ( ( rule__Classroom__NameAssignment_2 ) ) )
            // InternalClassroomDsl.g:1212:1: ( ( rule__Classroom__NameAssignment_2 ) )
            {
            // InternalClassroomDsl.g:1212:1: ( ( rule__Classroom__NameAssignment_2 ) )
            // InternalClassroomDsl.g:1213:2: ( rule__Classroom__NameAssignment_2 )
            {
             before(grammarAccess.getClassroomAccess().getNameAssignment_2()); 
            // InternalClassroomDsl.g:1214:2: ( rule__Classroom__NameAssignment_2 )
            // InternalClassroomDsl.g:1214:3: rule__Classroom__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Classroom__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getClassroomAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__2__Impl"


    // $ANTLR start "rule__Classroom__Group__3"
    // InternalClassroomDsl.g:1222:1: rule__Classroom__Group__3 : rule__Classroom__Group__3__Impl rule__Classroom__Group__4 ;
    public final void rule__Classroom__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1226:1: ( rule__Classroom__Group__3__Impl rule__Classroom__Group__4 )
            // InternalClassroomDsl.g:1227:2: rule__Classroom__Group__3__Impl rule__Classroom__Group__4
            {
            pushFollow(FOLLOW_9);
            rule__Classroom__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Classroom__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__3"


    // $ANTLR start "rule__Classroom__Group__3__Impl"
    // InternalClassroomDsl.g:1234:1: rule__Classroom__Group__3__Impl : ( 'capacity' ) ;
    public final void rule__Classroom__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1238:1: ( ( 'capacity' ) )
            // InternalClassroomDsl.g:1239:1: ( 'capacity' )
            {
            // InternalClassroomDsl.g:1239:1: ( 'capacity' )
            // InternalClassroomDsl.g:1240:2: 'capacity'
            {
             before(grammarAccess.getClassroomAccess().getCapacityKeyword_3()); 
            match(input,37,FOLLOW_2); 
             after(grammarAccess.getClassroomAccess().getCapacityKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__3__Impl"


    // $ANTLR start "rule__Classroom__Group__4"
    // InternalClassroomDsl.g:1249:1: rule__Classroom__Group__4 : rule__Classroom__Group__4__Impl rule__Classroom__Group__5 ;
    public final void rule__Classroom__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1253:1: ( rule__Classroom__Group__4__Impl rule__Classroom__Group__5 )
            // InternalClassroomDsl.g:1254:2: rule__Classroom__Group__4__Impl rule__Classroom__Group__5
            {
            pushFollow(FOLLOW_10);
            rule__Classroom__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Classroom__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__4"


    // $ANTLR start "rule__Classroom__Group__4__Impl"
    // InternalClassroomDsl.g:1261:1: rule__Classroom__Group__4__Impl : ( ( rule__Classroom__CapacityAssignment_4 ) ) ;
    public final void rule__Classroom__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1265:1: ( ( ( rule__Classroom__CapacityAssignment_4 ) ) )
            // InternalClassroomDsl.g:1266:1: ( ( rule__Classroom__CapacityAssignment_4 ) )
            {
            // InternalClassroomDsl.g:1266:1: ( ( rule__Classroom__CapacityAssignment_4 ) )
            // InternalClassroomDsl.g:1267:2: ( rule__Classroom__CapacityAssignment_4 )
            {
             before(grammarAccess.getClassroomAccess().getCapacityAssignment_4()); 
            // InternalClassroomDsl.g:1268:2: ( rule__Classroom__CapacityAssignment_4 )
            // InternalClassroomDsl.g:1268:3: rule__Classroom__CapacityAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__Classroom__CapacityAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getClassroomAccess().getCapacityAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__4__Impl"


    // $ANTLR start "rule__Classroom__Group__5"
    // InternalClassroomDsl.g:1276:1: rule__Classroom__Group__5 : rule__Classroom__Group__5__Impl rule__Classroom__Group__6 ;
    public final void rule__Classroom__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1280:1: ( rule__Classroom__Group__5__Impl rule__Classroom__Group__6 )
            // InternalClassroomDsl.g:1281:2: rule__Classroom__Group__5__Impl rule__Classroom__Group__6
            {
            pushFollow(FOLLOW_9);
            rule__Classroom__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Classroom__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__5"


    // $ANTLR start "rule__Classroom__Group__5__Impl"
    // InternalClassroomDsl.g:1288:1: rule__Classroom__Group__5__Impl : ( 'floor' ) ;
    public final void rule__Classroom__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1292:1: ( ( 'floor' ) )
            // InternalClassroomDsl.g:1293:1: ( 'floor' )
            {
            // InternalClassroomDsl.g:1293:1: ( 'floor' )
            // InternalClassroomDsl.g:1294:2: 'floor'
            {
             before(grammarAccess.getClassroomAccess().getFloorKeyword_5()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getClassroomAccess().getFloorKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__5__Impl"


    // $ANTLR start "rule__Classroom__Group__6"
    // InternalClassroomDsl.g:1303:1: rule__Classroom__Group__6 : rule__Classroom__Group__6__Impl rule__Classroom__Group__7 ;
    public final void rule__Classroom__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1307:1: ( rule__Classroom__Group__6__Impl rule__Classroom__Group__7 )
            // InternalClassroomDsl.g:1308:2: rule__Classroom__Group__6__Impl rule__Classroom__Group__7
            {
            pushFollow(FOLLOW_4);
            rule__Classroom__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Classroom__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__6"


    // $ANTLR start "rule__Classroom__Group__6__Impl"
    // InternalClassroomDsl.g:1315:1: rule__Classroom__Group__6__Impl : ( ( rule__Classroom__FloorAssignment_6 ) ) ;
    public final void rule__Classroom__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1319:1: ( ( ( rule__Classroom__FloorAssignment_6 ) ) )
            // InternalClassroomDsl.g:1320:1: ( ( rule__Classroom__FloorAssignment_6 ) )
            {
            // InternalClassroomDsl.g:1320:1: ( ( rule__Classroom__FloorAssignment_6 ) )
            // InternalClassroomDsl.g:1321:2: ( rule__Classroom__FloorAssignment_6 )
            {
             before(grammarAccess.getClassroomAccess().getFloorAssignment_6()); 
            // InternalClassroomDsl.g:1322:2: ( rule__Classroom__FloorAssignment_6 )
            // InternalClassroomDsl.g:1322:3: rule__Classroom__FloorAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__Classroom__FloorAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getClassroomAccess().getFloorAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__6__Impl"


    // $ANTLR start "rule__Classroom__Group__7"
    // InternalClassroomDsl.g:1330:1: rule__Classroom__Group__7 : rule__Classroom__Group__7__Impl rule__Classroom__Group__8 ;
    public final void rule__Classroom__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1334:1: ( rule__Classroom__Group__7__Impl rule__Classroom__Group__8 )
            // InternalClassroomDsl.g:1335:2: rule__Classroom__Group__7__Impl rule__Classroom__Group__8
            {
            pushFollow(FOLLOW_11);
            rule__Classroom__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Classroom__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__7"


    // $ANTLR start "rule__Classroom__Group__7__Impl"
    // InternalClassroomDsl.g:1342:1: rule__Classroom__Group__7__Impl : ( '{' ) ;
    public final void rule__Classroom__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1346:1: ( ( '{' ) )
            // InternalClassroomDsl.g:1347:1: ( '{' )
            {
            // InternalClassroomDsl.g:1347:1: ( '{' )
            // InternalClassroomDsl.g:1348:2: '{'
            {
             before(grammarAccess.getClassroomAccess().getLeftCurlyBracketKeyword_7()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getClassroomAccess().getLeftCurlyBracketKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__7__Impl"


    // $ANTLR start "rule__Classroom__Group__8"
    // InternalClassroomDsl.g:1357:1: rule__Classroom__Group__8 : rule__Classroom__Group__8__Impl rule__Classroom__Group__9 ;
    public final void rule__Classroom__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1361:1: ( rule__Classroom__Group__8__Impl rule__Classroom__Group__9 )
            // InternalClassroomDsl.g:1362:2: rule__Classroom__Group__8__Impl rule__Classroom__Group__9
            {
            pushFollow(FOLLOW_11);
            rule__Classroom__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Classroom__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__8"


    // $ANTLR start "rule__Classroom__Group__8__Impl"
    // InternalClassroomDsl.g:1369:1: rule__Classroom__Group__8__Impl : ( ( rule__Classroom__Alternatives_8 )* ) ;
    public final void rule__Classroom__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1373:1: ( ( ( rule__Classroom__Alternatives_8 )* ) )
            // InternalClassroomDsl.g:1374:1: ( ( rule__Classroom__Alternatives_8 )* )
            {
            // InternalClassroomDsl.g:1374:1: ( ( rule__Classroom__Alternatives_8 )* )
            // InternalClassroomDsl.g:1375:2: ( rule__Classroom__Alternatives_8 )*
            {
             before(grammarAccess.getClassroomAccess().getAlternatives_8()); 
            // InternalClassroomDsl.g:1376:2: ( rule__Classroom__Alternatives_8 )*
            loop14:
            do {
                int alt14=2;
                int LA14_0 = input.LA(1);

                if ( (LA14_0==39||(LA14_0>=41 && LA14_0<=42)||LA14_0==44) ) {
                    alt14=1;
                }


                switch (alt14) {
            	case 1 :
            	    // InternalClassroomDsl.g:1376:3: rule__Classroom__Alternatives_8
            	    {
            	    pushFollow(FOLLOW_12);
            	    rule__Classroom__Alternatives_8();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop14;
                }
            } while (true);

             after(grammarAccess.getClassroomAccess().getAlternatives_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__8__Impl"


    // $ANTLR start "rule__Classroom__Group__9"
    // InternalClassroomDsl.g:1384:1: rule__Classroom__Group__9 : rule__Classroom__Group__9__Impl ;
    public final void rule__Classroom__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1388:1: ( rule__Classroom__Group__9__Impl )
            // InternalClassroomDsl.g:1389:2: rule__Classroom__Group__9__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Classroom__Group__9__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__9"


    // $ANTLR start "rule__Classroom__Group__9__Impl"
    // InternalClassroomDsl.g:1395:1: rule__Classroom__Group__9__Impl : ( '}' ) ;
    public final void rule__Classroom__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1399:1: ( ( '}' ) )
            // InternalClassroomDsl.g:1400:1: ( '}' )
            {
            // InternalClassroomDsl.g:1400:1: ( '}' )
            // InternalClassroomDsl.g:1401:2: '}'
            {
             before(grammarAccess.getClassroomAccess().getRightCurlyBracketKeyword_9()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getClassroomAccess().getRightCurlyBracketKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__Group__9__Impl"


    // $ANTLR start "rule__Projector__Group__0"
    // InternalClassroomDsl.g:1411:1: rule__Projector__Group__0 : rule__Projector__Group__0__Impl rule__Projector__Group__1 ;
    public final void rule__Projector__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1415:1: ( rule__Projector__Group__0__Impl rule__Projector__Group__1 )
            // InternalClassroomDsl.g:1416:2: rule__Projector__Group__0__Impl rule__Projector__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__Projector__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Projector__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group__0"


    // $ANTLR start "rule__Projector__Group__0__Impl"
    // InternalClassroomDsl.g:1423:1: rule__Projector__Group__0__Impl : ( 'projector' ) ;
    public final void rule__Projector__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1427:1: ( ( 'projector' ) )
            // InternalClassroomDsl.g:1428:1: ( 'projector' )
            {
            // InternalClassroomDsl.g:1428:1: ( 'projector' )
            // InternalClassroomDsl.g:1429:2: 'projector'
            {
             before(grammarAccess.getProjectorAccess().getProjectorKeyword_0()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getProjectorAccess().getProjectorKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group__0__Impl"


    // $ANTLR start "rule__Projector__Group__1"
    // InternalClassroomDsl.g:1438:1: rule__Projector__Group__1 : rule__Projector__Group__1__Impl rule__Projector__Group__2 ;
    public final void rule__Projector__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1442:1: ( rule__Projector__Group__1__Impl rule__Projector__Group__2 )
            // InternalClassroomDsl.g:1443:2: rule__Projector__Group__1__Impl rule__Projector__Group__2
            {
            pushFollow(FOLLOW_13);
            rule__Projector__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Projector__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group__1"


    // $ANTLR start "rule__Projector__Group__1__Impl"
    // InternalClassroomDsl.g:1450:1: rule__Projector__Group__1__Impl : ( ( rule__Projector__IdAssignment_1 ) ) ;
    public final void rule__Projector__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1454:1: ( ( ( rule__Projector__IdAssignment_1 ) ) )
            // InternalClassroomDsl.g:1455:1: ( ( rule__Projector__IdAssignment_1 ) )
            {
            // InternalClassroomDsl.g:1455:1: ( ( rule__Projector__IdAssignment_1 ) )
            // InternalClassroomDsl.g:1456:2: ( rule__Projector__IdAssignment_1 )
            {
             before(grammarAccess.getProjectorAccess().getIdAssignment_1()); 
            // InternalClassroomDsl.g:1457:2: ( rule__Projector__IdAssignment_1 )
            // InternalClassroomDsl.g:1457:3: rule__Projector__IdAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Projector__IdAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getProjectorAccess().getIdAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group__1__Impl"


    // $ANTLR start "rule__Projector__Group__2"
    // InternalClassroomDsl.g:1465:1: rule__Projector__Group__2 : rule__Projector__Group__2__Impl ;
    public final void rule__Projector__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1469:1: ( rule__Projector__Group__2__Impl )
            // InternalClassroomDsl.g:1470:2: rule__Projector__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Projector__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group__2"


    // $ANTLR start "rule__Projector__Group__2__Impl"
    // InternalClassroomDsl.g:1476:1: rule__Projector__Group__2__Impl : ( ( rule__Projector__Group_2__0 )? ) ;
    public final void rule__Projector__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1480:1: ( ( ( rule__Projector__Group_2__0 )? ) )
            // InternalClassroomDsl.g:1481:1: ( ( rule__Projector__Group_2__0 )? )
            {
            // InternalClassroomDsl.g:1481:1: ( ( rule__Projector__Group_2__0 )? )
            // InternalClassroomDsl.g:1482:2: ( rule__Projector__Group_2__0 )?
            {
             before(grammarAccess.getProjectorAccess().getGroup_2()); 
            // InternalClassroomDsl.g:1483:2: ( rule__Projector__Group_2__0 )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==40) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalClassroomDsl.g:1483:3: rule__Projector__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Projector__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getProjectorAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group__2__Impl"


    // $ANTLR start "rule__Projector__Group_2__0"
    // InternalClassroomDsl.g:1492:1: rule__Projector__Group_2__0 : rule__Projector__Group_2__0__Impl rule__Projector__Group_2__1 ;
    public final void rule__Projector__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1496:1: ( rule__Projector__Group_2__0__Impl rule__Projector__Group_2__1 )
            // InternalClassroomDsl.g:1497:2: rule__Projector__Group_2__0__Impl rule__Projector__Group_2__1
            {
            pushFollow(FOLLOW_14);
            rule__Projector__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Projector__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group_2__0"


    // $ANTLR start "rule__Projector__Group_2__0__Impl"
    // InternalClassroomDsl.g:1504:1: rule__Projector__Group_2__0__Impl : ( 'state' ) ;
    public final void rule__Projector__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1508:1: ( ( 'state' ) )
            // InternalClassroomDsl.g:1509:1: ( 'state' )
            {
            // InternalClassroomDsl.g:1509:1: ( 'state' )
            // InternalClassroomDsl.g:1510:2: 'state'
            {
             before(grammarAccess.getProjectorAccess().getStateKeyword_2_0()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getProjectorAccess().getStateKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group_2__0__Impl"


    // $ANTLR start "rule__Projector__Group_2__1"
    // InternalClassroomDsl.g:1519:1: rule__Projector__Group_2__1 : rule__Projector__Group_2__1__Impl ;
    public final void rule__Projector__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1523:1: ( rule__Projector__Group_2__1__Impl )
            // InternalClassroomDsl.g:1524:2: rule__Projector__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Projector__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group_2__1"


    // $ANTLR start "rule__Projector__Group_2__1__Impl"
    // InternalClassroomDsl.g:1530:1: rule__Projector__Group_2__1__Impl : ( ( rule__Projector__StateAssignment_2_1 ) ) ;
    public final void rule__Projector__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1534:1: ( ( ( rule__Projector__StateAssignment_2_1 ) ) )
            // InternalClassroomDsl.g:1535:1: ( ( rule__Projector__StateAssignment_2_1 ) )
            {
            // InternalClassroomDsl.g:1535:1: ( ( rule__Projector__StateAssignment_2_1 ) )
            // InternalClassroomDsl.g:1536:2: ( rule__Projector__StateAssignment_2_1 )
            {
             before(grammarAccess.getProjectorAccess().getStateAssignment_2_1()); 
            // InternalClassroomDsl.g:1537:2: ( rule__Projector__StateAssignment_2_1 )
            // InternalClassroomDsl.g:1537:3: rule__Projector__StateAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__Projector__StateAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getProjectorAccess().getStateAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__Group_2__1__Impl"


    // $ANTLR start "rule__Light__Group__0"
    // InternalClassroomDsl.g:1546:1: rule__Light__Group__0 : rule__Light__Group__0__Impl rule__Light__Group__1 ;
    public final void rule__Light__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1550:1: ( rule__Light__Group__0__Impl rule__Light__Group__1 )
            // InternalClassroomDsl.g:1551:2: rule__Light__Group__0__Impl rule__Light__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__Light__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Light__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group__0"


    // $ANTLR start "rule__Light__Group__0__Impl"
    // InternalClassroomDsl.g:1558:1: rule__Light__Group__0__Impl : ( 'light' ) ;
    public final void rule__Light__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1562:1: ( ( 'light' ) )
            // InternalClassroomDsl.g:1563:1: ( 'light' )
            {
            // InternalClassroomDsl.g:1563:1: ( 'light' )
            // InternalClassroomDsl.g:1564:2: 'light'
            {
             before(grammarAccess.getLightAccess().getLightKeyword_0()); 
            match(input,41,FOLLOW_2); 
             after(grammarAccess.getLightAccess().getLightKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group__0__Impl"


    // $ANTLR start "rule__Light__Group__1"
    // InternalClassroomDsl.g:1573:1: rule__Light__Group__1 : rule__Light__Group__1__Impl rule__Light__Group__2 ;
    public final void rule__Light__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1577:1: ( rule__Light__Group__1__Impl rule__Light__Group__2 )
            // InternalClassroomDsl.g:1578:2: rule__Light__Group__1__Impl rule__Light__Group__2
            {
            pushFollow(FOLLOW_13);
            rule__Light__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Light__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group__1"


    // $ANTLR start "rule__Light__Group__1__Impl"
    // InternalClassroomDsl.g:1585:1: rule__Light__Group__1__Impl : ( ( rule__Light__IdAssignment_1 ) ) ;
    public final void rule__Light__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1589:1: ( ( ( rule__Light__IdAssignment_1 ) ) )
            // InternalClassroomDsl.g:1590:1: ( ( rule__Light__IdAssignment_1 ) )
            {
            // InternalClassroomDsl.g:1590:1: ( ( rule__Light__IdAssignment_1 ) )
            // InternalClassroomDsl.g:1591:2: ( rule__Light__IdAssignment_1 )
            {
             before(grammarAccess.getLightAccess().getIdAssignment_1()); 
            // InternalClassroomDsl.g:1592:2: ( rule__Light__IdAssignment_1 )
            // InternalClassroomDsl.g:1592:3: rule__Light__IdAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Light__IdAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getLightAccess().getIdAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group__1__Impl"


    // $ANTLR start "rule__Light__Group__2"
    // InternalClassroomDsl.g:1600:1: rule__Light__Group__2 : rule__Light__Group__2__Impl ;
    public final void rule__Light__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1604:1: ( rule__Light__Group__2__Impl )
            // InternalClassroomDsl.g:1605:2: rule__Light__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Light__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group__2"


    // $ANTLR start "rule__Light__Group__2__Impl"
    // InternalClassroomDsl.g:1611:1: rule__Light__Group__2__Impl : ( ( rule__Light__Group_2__0 )? ) ;
    public final void rule__Light__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1615:1: ( ( ( rule__Light__Group_2__0 )? ) )
            // InternalClassroomDsl.g:1616:1: ( ( rule__Light__Group_2__0 )? )
            {
            // InternalClassroomDsl.g:1616:1: ( ( rule__Light__Group_2__0 )? )
            // InternalClassroomDsl.g:1617:2: ( rule__Light__Group_2__0 )?
            {
             before(grammarAccess.getLightAccess().getGroup_2()); 
            // InternalClassroomDsl.g:1618:2: ( rule__Light__Group_2__0 )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==40) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalClassroomDsl.g:1618:3: rule__Light__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Light__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getLightAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group__2__Impl"


    // $ANTLR start "rule__Light__Group_2__0"
    // InternalClassroomDsl.g:1627:1: rule__Light__Group_2__0 : rule__Light__Group_2__0__Impl rule__Light__Group_2__1 ;
    public final void rule__Light__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1631:1: ( rule__Light__Group_2__0__Impl rule__Light__Group_2__1 )
            // InternalClassroomDsl.g:1632:2: rule__Light__Group_2__0__Impl rule__Light__Group_2__1
            {
            pushFollow(FOLLOW_14);
            rule__Light__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Light__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group_2__0"


    // $ANTLR start "rule__Light__Group_2__0__Impl"
    // InternalClassroomDsl.g:1639:1: rule__Light__Group_2__0__Impl : ( 'state' ) ;
    public final void rule__Light__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1643:1: ( ( 'state' ) )
            // InternalClassroomDsl.g:1644:1: ( 'state' )
            {
            // InternalClassroomDsl.g:1644:1: ( 'state' )
            // InternalClassroomDsl.g:1645:2: 'state'
            {
             before(grammarAccess.getLightAccess().getStateKeyword_2_0()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getLightAccess().getStateKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group_2__0__Impl"


    // $ANTLR start "rule__Light__Group_2__1"
    // InternalClassroomDsl.g:1654:1: rule__Light__Group_2__1 : rule__Light__Group_2__1__Impl ;
    public final void rule__Light__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1658:1: ( rule__Light__Group_2__1__Impl )
            // InternalClassroomDsl.g:1659:2: rule__Light__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Light__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group_2__1"


    // $ANTLR start "rule__Light__Group_2__1__Impl"
    // InternalClassroomDsl.g:1665:1: rule__Light__Group_2__1__Impl : ( ( rule__Light__StateAssignment_2_1 ) ) ;
    public final void rule__Light__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1669:1: ( ( ( rule__Light__StateAssignment_2_1 ) ) )
            // InternalClassroomDsl.g:1670:1: ( ( rule__Light__StateAssignment_2_1 ) )
            {
            // InternalClassroomDsl.g:1670:1: ( ( rule__Light__StateAssignment_2_1 ) )
            // InternalClassroomDsl.g:1671:2: ( rule__Light__StateAssignment_2_1 )
            {
             before(grammarAccess.getLightAccess().getStateAssignment_2_1()); 
            // InternalClassroomDsl.g:1672:2: ( rule__Light__StateAssignment_2_1 )
            // InternalClassroomDsl.g:1672:3: rule__Light__StateAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__Light__StateAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getLightAccess().getStateAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__Group_2__1__Impl"


    // $ANTLR start "rule__HVAC__Group__0"
    // InternalClassroomDsl.g:1681:1: rule__HVAC__Group__0 : rule__HVAC__Group__0__Impl rule__HVAC__Group__1 ;
    public final void rule__HVAC__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1685:1: ( rule__HVAC__Group__0__Impl rule__HVAC__Group__1 )
            // InternalClassroomDsl.g:1686:2: rule__HVAC__Group__0__Impl rule__HVAC__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__HVAC__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__HVAC__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group__0"


    // $ANTLR start "rule__HVAC__Group__0__Impl"
    // InternalClassroomDsl.g:1693:1: rule__HVAC__Group__0__Impl : ( 'hvac' ) ;
    public final void rule__HVAC__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1697:1: ( ( 'hvac' ) )
            // InternalClassroomDsl.g:1698:1: ( 'hvac' )
            {
            // InternalClassroomDsl.g:1698:1: ( 'hvac' )
            // InternalClassroomDsl.g:1699:2: 'hvac'
            {
             before(grammarAccess.getHVACAccess().getHvacKeyword_0()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getHVACAccess().getHvacKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group__0__Impl"


    // $ANTLR start "rule__HVAC__Group__1"
    // InternalClassroomDsl.g:1708:1: rule__HVAC__Group__1 : rule__HVAC__Group__1__Impl rule__HVAC__Group__2 ;
    public final void rule__HVAC__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1712:1: ( rule__HVAC__Group__1__Impl rule__HVAC__Group__2 )
            // InternalClassroomDsl.g:1713:2: rule__HVAC__Group__1__Impl rule__HVAC__Group__2
            {
            pushFollow(FOLLOW_15);
            rule__HVAC__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__HVAC__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group__1"


    // $ANTLR start "rule__HVAC__Group__1__Impl"
    // InternalClassroomDsl.g:1720:1: rule__HVAC__Group__1__Impl : ( ( rule__HVAC__IdAssignment_1 ) ) ;
    public final void rule__HVAC__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1724:1: ( ( ( rule__HVAC__IdAssignment_1 ) ) )
            // InternalClassroomDsl.g:1725:1: ( ( rule__HVAC__IdAssignment_1 ) )
            {
            // InternalClassroomDsl.g:1725:1: ( ( rule__HVAC__IdAssignment_1 ) )
            // InternalClassroomDsl.g:1726:2: ( rule__HVAC__IdAssignment_1 )
            {
             before(grammarAccess.getHVACAccess().getIdAssignment_1()); 
            // InternalClassroomDsl.g:1727:2: ( rule__HVAC__IdAssignment_1 )
            // InternalClassroomDsl.g:1727:3: rule__HVAC__IdAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__HVAC__IdAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getHVACAccess().getIdAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group__1__Impl"


    // $ANTLR start "rule__HVAC__Group__2"
    // InternalClassroomDsl.g:1735:1: rule__HVAC__Group__2 : rule__HVAC__Group__2__Impl rule__HVAC__Group__3 ;
    public final void rule__HVAC__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1739:1: ( rule__HVAC__Group__2__Impl rule__HVAC__Group__3 )
            // InternalClassroomDsl.g:1740:2: rule__HVAC__Group__2__Impl rule__HVAC__Group__3
            {
            pushFollow(FOLLOW_15);
            rule__HVAC__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__HVAC__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group__2"


    // $ANTLR start "rule__HVAC__Group__2__Impl"
    // InternalClassroomDsl.g:1747:1: rule__HVAC__Group__2__Impl : ( ( rule__HVAC__Group_2__0 )? ) ;
    public final void rule__HVAC__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1751:1: ( ( ( rule__HVAC__Group_2__0 )? ) )
            // InternalClassroomDsl.g:1752:1: ( ( rule__HVAC__Group_2__0 )? )
            {
            // InternalClassroomDsl.g:1752:1: ( ( rule__HVAC__Group_2__0 )? )
            // InternalClassroomDsl.g:1753:2: ( rule__HVAC__Group_2__0 )?
            {
             before(grammarAccess.getHVACAccess().getGroup_2()); 
            // InternalClassroomDsl.g:1754:2: ( rule__HVAC__Group_2__0 )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==40) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalClassroomDsl.g:1754:3: rule__HVAC__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__HVAC__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getHVACAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group__2__Impl"


    // $ANTLR start "rule__HVAC__Group__3"
    // InternalClassroomDsl.g:1762:1: rule__HVAC__Group__3 : rule__HVAC__Group__3__Impl ;
    public final void rule__HVAC__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1766:1: ( rule__HVAC__Group__3__Impl )
            // InternalClassroomDsl.g:1767:2: rule__HVAC__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__HVAC__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group__3"


    // $ANTLR start "rule__HVAC__Group__3__Impl"
    // InternalClassroomDsl.g:1773:1: rule__HVAC__Group__3__Impl : ( ( rule__HVAC__Group_3__0 )? ) ;
    public final void rule__HVAC__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1777:1: ( ( ( rule__HVAC__Group_3__0 )? ) )
            // InternalClassroomDsl.g:1778:1: ( ( rule__HVAC__Group_3__0 )? )
            {
            // InternalClassroomDsl.g:1778:1: ( ( rule__HVAC__Group_3__0 )? )
            // InternalClassroomDsl.g:1779:2: ( rule__HVAC__Group_3__0 )?
            {
             before(grammarAccess.getHVACAccess().getGroup_3()); 
            // InternalClassroomDsl.g:1780:2: ( rule__HVAC__Group_3__0 )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==43) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalClassroomDsl.g:1780:3: rule__HVAC__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__HVAC__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getHVACAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group__3__Impl"


    // $ANTLR start "rule__HVAC__Group_2__0"
    // InternalClassroomDsl.g:1789:1: rule__HVAC__Group_2__0 : rule__HVAC__Group_2__0__Impl rule__HVAC__Group_2__1 ;
    public final void rule__HVAC__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1793:1: ( rule__HVAC__Group_2__0__Impl rule__HVAC__Group_2__1 )
            // InternalClassroomDsl.g:1794:2: rule__HVAC__Group_2__0__Impl rule__HVAC__Group_2__1
            {
            pushFollow(FOLLOW_14);
            rule__HVAC__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__HVAC__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group_2__0"


    // $ANTLR start "rule__HVAC__Group_2__0__Impl"
    // InternalClassroomDsl.g:1801:1: rule__HVAC__Group_2__0__Impl : ( 'state' ) ;
    public final void rule__HVAC__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1805:1: ( ( 'state' ) )
            // InternalClassroomDsl.g:1806:1: ( 'state' )
            {
            // InternalClassroomDsl.g:1806:1: ( 'state' )
            // InternalClassroomDsl.g:1807:2: 'state'
            {
             before(grammarAccess.getHVACAccess().getStateKeyword_2_0()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getHVACAccess().getStateKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group_2__0__Impl"


    // $ANTLR start "rule__HVAC__Group_2__1"
    // InternalClassroomDsl.g:1816:1: rule__HVAC__Group_2__1 : rule__HVAC__Group_2__1__Impl ;
    public final void rule__HVAC__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1820:1: ( rule__HVAC__Group_2__1__Impl )
            // InternalClassroomDsl.g:1821:2: rule__HVAC__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__HVAC__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group_2__1"


    // $ANTLR start "rule__HVAC__Group_2__1__Impl"
    // InternalClassroomDsl.g:1827:1: rule__HVAC__Group_2__1__Impl : ( ( rule__HVAC__StateAssignment_2_1 ) ) ;
    public final void rule__HVAC__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1831:1: ( ( ( rule__HVAC__StateAssignment_2_1 ) ) )
            // InternalClassroomDsl.g:1832:1: ( ( rule__HVAC__StateAssignment_2_1 ) )
            {
            // InternalClassroomDsl.g:1832:1: ( ( rule__HVAC__StateAssignment_2_1 ) )
            // InternalClassroomDsl.g:1833:2: ( rule__HVAC__StateAssignment_2_1 )
            {
             before(grammarAccess.getHVACAccess().getStateAssignment_2_1()); 
            // InternalClassroomDsl.g:1834:2: ( rule__HVAC__StateAssignment_2_1 )
            // InternalClassroomDsl.g:1834:3: rule__HVAC__StateAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__HVAC__StateAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getHVACAccess().getStateAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group_2__1__Impl"


    // $ANTLR start "rule__HVAC__Group_3__0"
    // InternalClassroomDsl.g:1843:1: rule__HVAC__Group_3__0 : rule__HVAC__Group_3__0__Impl rule__HVAC__Group_3__1 ;
    public final void rule__HVAC__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1847:1: ( rule__HVAC__Group_3__0__Impl rule__HVAC__Group_3__1 )
            // InternalClassroomDsl.g:1848:2: rule__HVAC__Group_3__0__Impl rule__HVAC__Group_3__1
            {
            pushFollow(FOLLOW_16);
            rule__HVAC__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__HVAC__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group_3__0"


    // $ANTLR start "rule__HVAC__Group_3__0__Impl"
    // InternalClassroomDsl.g:1855:1: rule__HVAC__Group_3__0__Impl : ( 'mode' ) ;
    public final void rule__HVAC__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1859:1: ( ( 'mode' ) )
            // InternalClassroomDsl.g:1860:1: ( 'mode' )
            {
            // InternalClassroomDsl.g:1860:1: ( 'mode' )
            // InternalClassroomDsl.g:1861:2: 'mode'
            {
             before(grammarAccess.getHVACAccess().getModeKeyword_3_0()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getHVACAccess().getModeKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group_3__0__Impl"


    // $ANTLR start "rule__HVAC__Group_3__1"
    // InternalClassroomDsl.g:1870:1: rule__HVAC__Group_3__1 : rule__HVAC__Group_3__1__Impl ;
    public final void rule__HVAC__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1874:1: ( rule__HVAC__Group_3__1__Impl )
            // InternalClassroomDsl.g:1875:2: rule__HVAC__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__HVAC__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group_3__1"


    // $ANTLR start "rule__HVAC__Group_3__1__Impl"
    // InternalClassroomDsl.g:1881:1: rule__HVAC__Group_3__1__Impl : ( ( rule__HVAC__ModeAssignment_3_1 ) ) ;
    public final void rule__HVAC__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1885:1: ( ( ( rule__HVAC__ModeAssignment_3_1 ) ) )
            // InternalClassroomDsl.g:1886:1: ( ( rule__HVAC__ModeAssignment_3_1 ) )
            {
            // InternalClassroomDsl.g:1886:1: ( ( rule__HVAC__ModeAssignment_3_1 ) )
            // InternalClassroomDsl.g:1887:2: ( rule__HVAC__ModeAssignment_3_1 )
            {
             before(grammarAccess.getHVACAccess().getModeAssignment_3_1()); 
            // InternalClassroomDsl.g:1888:2: ( rule__HVAC__ModeAssignment_3_1 )
            // InternalClassroomDsl.g:1888:3: rule__HVAC__ModeAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__HVAC__ModeAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getHVACAccess().getModeAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__Group_3__1__Impl"


    // $ANTLR start "rule__Sensor__Group__0"
    // InternalClassroomDsl.g:1897:1: rule__Sensor__Group__0 : rule__Sensor__Group__0__Impl rule__Sensor__Group__1 ;
    public final void rule__Sensor__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1901:1: ( rule__Sensor__Group__0__Impl rule__Sensor__Group__1 )
            // InternalClassroomDsl.g:1902:2: rule__Sensor__Group__0__Impl rule__Sensor__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__Sensor__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sensor__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__0"


    // $ANTLR start "rule__Sensor__Group__0__Impl"
    // InternalClassroomDsl.g:1909:1: rule__Sensor__Group__0__Impl : ( 'sensor' ) ;
    public final void rule__Sensor__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1913:1: ( ( 'sensor' ) )
            // InternalClassroomDsl.g:1914:1: ( 'sensor' )
            {
            // InternalClassroomDsl.g:1914:1: ( 'sensor' )
            // InternalClassroomDsl.g:1915:2: 'sensor'
            {
             before(grammarAccess.getSensorAccess().getSensorKeyword_0()); 
            match(input,44,FOLLOW_2); 
             after(grammarAccess.getSensorAccess().getSensorKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__0__Impl"


    // $ANTLR start "rule__Sensor__Group__1"
    // InternalClassroomDsl.g:1924:1: rule__Sensor__Group__1 : rule__Sensor__Group__1__Impl rule__Sensor__Group__2 ;
    public final void rule__Sensor__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1928:1: ( rule__Sensor__Group__1__Impl rule__Sensor__Group__2 )
            // InternalClassroomDsl.g:1929:2: rule__Sensor__Group__1__Impl rule__Sensor__Group__2
            {
            pushFollow(FOLLOW_17);
            rule__Sensor__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sensor__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__1"


    // $ANTLR start "rule__Sensor__Group__1__Impl"
    // InternalClassroomDsl.g:1936:1: rule__Sensor__Group__1__Impl : ( ( rule__Sensor__IdAssignment_1 ) ) ;
    public final void rule__Sensor__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1940:1: ( ( ( rule__Sensor__IdAssignment_1 ) ) )
            // InternalClassroomDsl.g:1941:1: ( ( rule__Sensor__IdAssignment_1 ) )
            {
            // InternalClassroomDsl.g:1941:1: ( ( rule__Sensor__IdAssignment_1 ) )
            // InternalClassroomDsl.g:1942:2: ( rule__Sensor__IdAssignment_1 )
            {
             before(grammarAccess.getSensorAccess().getIdAssignment_1()); 
            // InternalClassroomDsl.g:1943:2: ( rule__Sensor__IdAssignment_1 )
            // InternalClassroomDsl.g:1943:3: rule__Sensor__IdAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Sensor__IdAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSensorAccess().getIdAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__1__Impl"


    // $ANTLR start "rule__Sensor__Group__2"
    // InternalClassroomDsl.g:1951:1: rule__Sensor__Group__2 : rule__Sensor__Group__2__Impl rule__Sensor__Group__3 ;
    public final void rule__Sensor__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1955:1: ( rule__Sensor__Group__2__Impl rule__Sensor__Group__3 )
            // InternalClassroomDsl.g:1956:2: rule__Sensor__Group__2__Impl rule__Sensor__Group__3
            {
            pushFollow(FOLLOW_18);
            rule__Sensor__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sensor__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__2"


    // $ANTLR start "rule__Sensor__Group__2__Impl"
    // InternalClassroomDsl.g:1963:1: rule__Sensor__Group__2__Impl : ( 'type' ) ;
    public final void rule__Sensor__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1967:1: ( ( 'type' ) )
            // InternalClassroomDsl.g:1968:1: ( 'type' )
            {
            // InternalClassroomDsl.g:1968:1: ( 'type' )
            // InternalClassroomDsl.g:1969:2: 'type'
            {
             before(grammarAccess.getSensorAccess().getTypeKeyword_2()); 
            match(input,45,FOLLOW_2); 
             after(grammarAccess.getSensorAccess().getTypeKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__2__Impl"


    // $ANTLR start "rule__Sensor__Group__3"
    // InternalClassroomDsl.g:1978:1: rule__Sensor__Group__3 : rule__Sensor__Group__3__Impl rule__Sensor__Group__4 ;
    public final void rule__Sensor__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1982:1: ( rule__Sensor__Group__3__Impl rule__Sensor__Group__4 )
            // InternalClassroomDsl.g:1983:2: rule__Sensor__Group__3__Impl rule__Sensor__Group__4
            {
            pushFollow(FOLLOW_19);
            rule__Sensor__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sensor__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__3"


    // $ANTLR start "rule__Sensor__Group__3__Impl"
    // InternalClassroomDsl.g:1990:1: rule__Sensor__Group__3__Impl : ( ( rule__Sensor__TypeAssignment_3 ) ) ;
    public final void rule__Sensor__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:1994:1: ( ( ( rule__Sensor__TypeAssignment_3 ) ) )
            // InternalClassroomDsl.g:1995:1: ( ( rule__Sensor__TypeAssignment_3 ) )
            {
            // InternalClassroomDsl.g:1995:1: ( ( rule__Sensor__TypeAssignment_3 ) )
            // InternalClassroomDsl.g:1996:2: ( rule__Sensor__TypeAssignment_3 )
            {
             before(grammarAccess.getSensorAccess().getTypeAssignment_3()); 
            // InternalClassroomDsl.g:1997:2: ( rule__Sensor__TypeAssignment_3 )
            // InternalClassroomDsl.g:1997:3: rule__Sensor__TypeAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Sensor__TypeAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getSensorAccess().getTypeAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__3__Impl"


    // $ANTLR start "rule__Sensor__Group__4"
    // InternalClassroomDsl.g:2005:1: rule__Sensor__Group__4 : rule__Sensor__Group__4__Impl rule__Sensor__Group__5 ;
    public final void rule__Sensor__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2009:1: ( rule__Sensor__Group__4__Impl rule__Sensor__Group__5 )
            // InternalClassroomDsl.g:2010:2: rule__Sensor__Group__4__Impl rule__Sensor__Group__5
            {
            pushFollow(FOLLOW_9);
            rule__Sensor__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sensor__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__4"


    // $ANTLR start "rule__Sensor__Group__4__Impl"
    // InternalClassroomDsl.g:2017:1: rule__Sensor__Group__4__Impl : ( 'interval' ) ;
    public final void rule__Sensor__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2021:1: ( ( 'interval' ) )
            // InternalClassroomDsl.g:2022:1: ( 'interval' )
            {
            // InternalClassroomDsl.g:2022:1: ( 'interval' )
            // InternalClassroomDsl.g:2023:2: 'interval'
            {
             before(grammarAccess.getSensorAccess().getIntervalKeyword_4()); 
            match(input,46,FOLLOW_2); 
             after(grammarAccess.getSensorAccess().getIntervalKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__4__Impl"


    // $ANTLR start "rule__Sensor__Group__5"
    // InternalClassroomDsl.g:2032:1: rule__Sensor__Group__5 : rule__Sensor__Group__5__Impl rule__Sensor__Group__6 ;
    public final void rule__Sensor__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2036:1: ( rule__Sensor__Group__5__Impl rule__Sensor__Group__6 )
            // InternalClassroomDsl.g:2037:2: rule__Sensor__Group__5__Impl rule__Sensor__Group__6
            {
            pushFollow(FOLLOW_20);
            rule__Sensor__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sensor__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__5"


    // $ANTLR start "rule__Sensor__Group__5__Impl"
    // InternalClassroomDsl.g:2044:1: rule__Sensor__Group__5__Impl : ( ( rule__Sensor__IntervalMinutesAssignment_5 ) ) ;
    public final void rule__Sensor__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2048:1: ( ( ( rule__Sensor__IntervalMinutesAssignment_5 ) ) )
            // InternalClassroomDsl.g:2049:1: ( ( rule__Sensor__IntervalMinutesAssignment_5 ) )
            {
            // InternalClassroomDsl.g:2049:1: ( ( rule__Sensor__IntervalMinutesAssignment_5 ) )
            // InternalClassroomDsl.g:2050:2: ( rule__Sensor__IntervalMinutesAssignment_5 )
            {
             before(grammarAccess.getSensorAccess().getIntervalMinutesAssignment_5()); 
            // InternalClassroomDsl.g:2051:2: ( rule__Sensor__IntervalMinutesAssignment_5 )
            // InternalClassroomDsl.g:2051:3: rule__Sensor__IntervalMinutesAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Sensor__IntervalMinutesAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getSensorAccess().getIntervalMinutesAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__5__Impl"


    // $ANTLR start "rule__Sensor__Group__6"
    // InternalClassroomDsl.g:2059:1: rule__Sensor__Group__6 : rule__Sensor__Group__6__Impl ;
    public final void rule__Sensor__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2063:1: ( rule__Sensor__Group__6__Impl )
            // InternalClassroomDsl.g:2064:2: rule__Sensor__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Sensor__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__6"


    // $ANTLR start "rule__Sensor__Group__6__Impl"
    // InternalClassroomDsl.g:2070:1: rule__Sensor__Group__6__Impl : ( 'min' ) ;
    public final void rule__Sensor__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2074:1: ( ( 'min' ) )
            // InternalClassroomDsl.g:2075:1: ( 'min' )
            {
            // InternalClassroomDsl.g:2075:1: ( 'min' )
            // InternalClassroomDsl.g:2076:2: 'min'
            {
             before(grammarAccess.getSensorAccess().getMinKeyword_6()); 
            match(input,47,FOLLOW_2); 
             after(grammarAccess.getSensorAccess().getMinKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__Group__6__Impl"


    // $ANTLR start "rule__Course__Group__0"
    // InternalClassroomDsl.g:2086:1: rule__Course__Group__0 : rule__Course__Group__0__Impl rule__Course__Group__1 ;
    public final void rule__Course__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2090:1: ( rule__Course__Group__0__Impl rule__Course__Group__1 )
            // InternalClassroomDsl.g:2091:2: rule__Course__Group__0__Impl rule__Course__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__Course__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Course__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__0"


    // $ANTLR start "rule__Course__Group__0__Impl"
    // InternalClassroomDsl.g:2098:1: rule__Course__Group__0__Impl : ( 'course' ) ;
    public final void rule__Course__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2102:1: ( ( 'course' ) )
            // InternalClassroomDsl.g:2103:1: ( 'course' )
            {
            // InternalClassroomDsl.g:2103:1: ( 'course' )
            // InternalClassroomDsl.g:2104:2: 'course'
            {
             before(grammarAccess.getCourseAccess().getCourseKeyword_0()); 
            match(input,48,FOLLOW_2); 
             after(grammarAccess.getCourseAccess().getCourseKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__0__Impl"


    // $ANTLR start "rule__Course__Group__1"
    // InternalClassroomDsl.g:2113:1: rule__Course__Group__1 : rule__Course__Group__1__Impl rule__Course__Group__2 ;
    public final void rule__Course__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2117:1: ( rule__Course__Group__1__Impl rule__Course__Group__2 )
            // InternalClassroomDsl.g:2118:2: rule__Course__Group__1__Impl rule__Course__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__Course__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Course__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__1"


    // $ANTLR start "rule__Course__Group__1__Impl"
    // InternalClassroomDsl.g:2125:1: rule__Course__Group__1__Impl : ( ( rule__Course__CodeAssignment_1 ) ) ;
    public final void rule__Course__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2129:1: ( ( ( rule__Course__CodeAssignment_1 ) ) )
            // InternalClassroomDsl.g:2130:1: ( ( rule__Course__CodeAssignment_1 ) )
            {
            // InternalClassroomDsl.g:2130:1: ( ( rule__Course__CodeAssignment_1 ) )
            // InternalClassroomDsl.g:2131:2: ( rule__Course__CodeAssignment_1 )
            {
             before(grammarAccess.getCourseAccess().getCodeAssignment_1()); 
            // InternalClassroomDsl.g:2132:2: ( rule__Course__CodeAssignment_1 )
            // InternalClassroomDsl.g:2132:3: rule__Course__CodeAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Course__CodeAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCourseAccess().getCodeAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__1__Impl"


    // $ANTLR start "rule__Course__Group__2"
    // InternalClassroomDsl.g:2140:1: rule__Course__Group__2 : rule__Course__Group__2__Impl rule__Course__Group__3 ;
    public final void rule__Course__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2144:1: ( rule__Course__Group__2__Impl rule__Course__Group__3 )
            // InternalClassroomDsl.g:2145:2: rule__Course__Group__2__Impl rule__Course__Group__3
            {
            pushFollow(FOLLOW_21);
            rule__Course__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Course__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__2"


    // $ANTLR start "rule__Course__Group__2__Impl"
    // InternalClassroomDsl.g:2152:1: rule__Course__Group__2__Impl : ( ( rule__Course__NameAssignment_2 ) ) ;
    public final void rule__Course__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2156:1: ( ( ( rule__Course__NameAssignment_2 ) ) )
            // InternalClassroomDsl.g:2157:1: ( ( rule__Course__NameAssignment_2 ) )
            {
            // InternalClassroomDsl.g:2157:1: ( ( rule__Course__NameAssignment_2 ) )
            // InternalClassroomDsl.g:2158:2: ( rule__Course__NameAssignment_2 )
            {
             before(grammarAccess.getCourseAccess().getNameAssignment_2()); 
            // InternalClassroomDsl.g:2159:2: ( rule__Course__NameAssignment_2 )
            // InternalClassroomDsl.g:2159:3: rule__Course__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Course__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getCourseAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__2__Impl"


    // $ANTLR start "rule__Course__Group__3"
    // InternalClassroomDsl.g:2167:1: rule__Course__Group__3 : rule__Course__Group__3__Impl rule__Course__Group__4 ;
    public final void rule__Course__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2171:1: ( rule__Course__Group__3__Impl rule__Course__Group__4 )
            // InternalClassroomDsl.g:2172:2: rule__Course__Group__3__Impl rule__Course__Group__4
            {
            pushFollow(FOLLOW_9);
            rule__Course__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Course__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__3"


    // $ANTLR start "rule__Course__Group__3__Impl"
    // InternalClassroomDsl.g:2179:1: rule__Course__Group__3__Impl : ( 'enrolled' ) ;
    public final void rule__Course__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2183:1: ( ( 'enrolled' ) )
            // InternalClassroomDsl.g:2184:1: ( 'enrolled' )
            {
            // InternalClassroomDsl.g:2184:1: ( 'enrolled' )
            // InternalClassroomDsl.g:2185:2: 'enrolled'
            {
             before(grammarAccess.getCourseAccess().getEnrolledKeyword_3()); 
            match(input,49,FOLLOW_2); 
             after(grammarAccess.getCourseAccess().getEnrolledKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__3__Impl"


    // $ANTLR start "rule__Course__Group__4"
    // InternalClassroomDsl.g:2194:1: rule__Course__Group__4 : rule__Course__Group__4__Impl rule__Course__Group__5 ;
    public final void rule__Course__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2198:1: ( rule__Course__Group__4__Impl rule__Course__Group__5 )
            // InternalClassroomDsl.g:2199:2: rule__Course__Group__4__Impl rule__Course__Group__5
            {
            pushFollow(FOLLOW_4);
            rule__Course__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Course__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__4"


    // $ANTLR start "rule__Course__Group__4__Impl"
    // InternalClassroomDsl.g:2206:1: rule__Course__Group__4__Impl : ( ( rule__Course__EnrolledCountAssignment_4 ) ) ;
    public final void rule__Course__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2210:1: ( ( ( rule__Course__EnrolledCountAssignment_4 ) ) )
            // InternalClassroomDsl.g:2211:1: ( ( rule__Course__EnrolledCountAssignment_4 ) )
            {
            // InternalClassroomDsl.g:2211:1: ( ( rule__Course__EnrolledCountAssignment_4 ) )
            // InternalClassroomDsl.g:2212:2: ( rule__Course__EnrolledCountAssignment_4 )
            {
             before(grammarAccess.getCourseAccess().getEnrolledCountAssignment_4()); 
            // InternalClassroomDsl.g:2213:2: ( rule__Course__EnrolledCountAssignment_4 )
            // InternalClassroomDsl.g:2213:3: rule__Course__EnrolledCountAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__Course__EnrolledCountAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getCourseAccess().getEnrolledCountAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__4__Impl"


    // $ANTLR start "rule__Course__Group__5"
    // InternalClassroomDsl.g:2221:1: rule__Course__Group__5 : rule__Course__Group__5__Impl rule__Course__Group__6 ;
    public final void rule__Course__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2225:1: ( rule__Course__Group__5__Impl rule__Course__Group__6 )
            // InternalClassroomDsl.g:2226:2: rule__Course__Group__5__Impl rule__Course__Group__6
            {
            pushFollow(FOLLOW_22);
            rule__Course__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Course__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__5"


    // $ANTLR start "rule__Course__Group__5__Impl"
    // InternalClassroomDsl.g:2233:1: rule__Course__Group__5__Impl : ( '{' ) ;
    public final void rule__Course__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2237:1: ( ( '{' ) )
            // InternalClassroomDsl.g:2238:1: ( '{' )
            {
            // InternalClassroomDsl.g:2238:1: ( '{' )
            // InternalClassroomDsl.g:2239:2: '{'
            {
             before(grammarAccess.getCourseAccess().getLeftCurlyBracketKeyword_5()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getCourseAccess().getLeftCurlyBracketKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__5__Impl"


    // $ANTLR start "rule__Course__Group__6"
    // InternalClassroomDsl.g:2248:1: rule__Course__Group__6 : rule__Course__Group__6__Impl rule__Course__Group__7 ;
    public final void rule__Course__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2252:1: ( rule__Course__Group__6__Impl rule__Course__Group__7 )
            // InternalClassroomDsl.g:2253:2: rule__Course__Group__6__Impl rule__Course__Group__7
            {
            pushFollow(FOLLOW_22);
            rule__Course__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Course__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__6"


    // $ANTLR start "rule__Course__Group__6__Impl"
    // InternalClassroomDsl.g:2260:1: rule__Course__Group__6__Impl : ( ( rule__Course__SlotsAssignment_6 )* ) ;
    public final void rule__Course__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2264:1: ( ( ( rule__Course__SlotsAssignment_6 )* ) )
            // InternalClassroomDsl.g:2265:1: ( ( rule__Course__SlotsAssignment_6 )* )
            {
            // InternalClassroomDsl.g:2265:1: ( ( rule__Course__SlotsAssignment_6 )* )
            // InternalClassroomDsl.g:2266:2: ( rule__Course__SlotsAssignment_6 )*
            {
             before(grammarAccess.getCourseAccess().getSlotsAssignment_6()); 
            // InternalClassroomDsl.g:2267:2: ( rule__Course__SlotsAssignment_6 )*
            loop19:
            do {
                int alt19=2;
                int LA19_0 = input.LA(1);

                if ( (LA19_0==50) ) {
                    alt19=1;
                }


                switch (alt19) {
            	case 1 :
            	    // InternalClassroomDsl.g:2267:3: rule__Course__SlotsAssignment_6
            	    {
            	    pushFollow(FOLLOW_23);
            	    rule__Course__SlotsAssignment_6();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop19;
                }
            } while (true);

             after(grammarAccess.getCourseAccess().getSlotsAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__6__Impl"


    // $ANTLR start "rule__Course__Group__7"
    // InternalClassroomDsl.g:2275:1: rule__Course__Group__7 : rule__Course__Group__7__Impl ;
    public final void rule__Course__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2279:1: ( rule__Course__Group__7__Impl )
            // InternalClassroomDsl.g:2280:2: rule__Course__Group__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Course__Group__7__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__7"


    // $ANTLR start "rule__Course__Group__7__Impl"
    // InternalClassroomDsl.g:2286:1: rule__Course__Group__7__Impl : ( '}' ) ;
    public final void rule__Course__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2290:1: ( ( '}' ) )
            // InternalClassroomDsl.g:2291:1: ( '}' )
            {
            // InternalClassroomDsl.g:2291:1: ( '}' )
            // InternalClassroomDsl.g:2292:2: '}'
            {
             before(grammarAccess.getCourseAccess().getRightCurlyBracketKeyword_7()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getCourseAccess().getRightCurlyBracketKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__Group__7__Impl"


    // $ANTLR start "rule__ScheduleSlot__Group__0"
    // InternalClassroomDsl.g:2302:1: rule__ScheduleSlot__Group__0 : rule__ScheduleSlot__Group__0__Impl rule__ScheduleSlot__Group__1 ;
    public final void rule__ScheduleSlot__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2306:1: ( rule__ScheduleSlot__Group__0__Impl rule__ScheduleSlot__Group__1 )
            // InternalClassroomDsl.g:2307:2: rule__ScheduleSlot__Group__0__Impl rule__ScheduleSlot__Group__1
            {
            pushFollow(FOLLOW_24);
            rule__ScheduleSlot__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__0"


    // $ANTLR start "rule__ScheduleSlot__Group__0__Impl"
    // InternalClassroomDsl.g:2314:1: rule__ScheduleSlot__Group__0__Impl : ( 'slot' ) ;
    public final void rule__ScheduleSlot__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2318:1: ( ( 'slot' ) )
            // InternalClassroomDsl.g:2319:1: ( 'slot' )
            {
            // InternalClassroomDsl.g:2319:1: ( 'slot' )
            // InternalClassroomDsl.g:2320:2: 'slot'
            {
             before(grammarAccess.getScheduleSlotAccess().getSlotKeyword_0()); 
            match(input,50,FOLLOW_2); 
             after(grammarAccess.getScheduleSlotAccess().getSlotKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__0__Impl"


    // $ANTLR start "rule__ScheduleSlot__Group__1"
    // InternalClassroomDsl.g:2329:1: rule__ScheduleSlot__Group__1 : rule__ScheduleSlot__Group__1__Impl rule__ScheduleSlot__Group__2 ;
    public final void rule__ScheduleSlot__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2333:1: ( rule__ScheduleSlot__Group__1__Impl rule__ScheduleSlot__Group__2 )
            // InternalClassroomDsl.g:2334:2: rule__ScheduleSlot__Group__1__Impl rule__ScheduleSlot__Group__2
            {
            pushFollow(FOLLOW_25);
            rule__ScheduleSlot__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__1"


    // $ANTLR start "rule__ScheduleSlot__Group__1__Impl"
    // InternalClassroomDsl.g:2341:1: rule__ScheduleSlot__Group__1__Impl : ( ( rule__ScheduleSlot__DayAssignment_1 ) ) ;
    public final void rule__ScheduleSlot__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2345:1: ( ( ( rule__ScheduleSlot__DayAssignment_1 ) ) )
            // InternalClassroomDsl.g:2346:1: ( ( rule__ScheduleSlot__DayAssignment_1 ) )
            {
            // InternalClassroomDsl.g:2346:1: ( ( rule__ScheduleSlot__DayAssignment_1 ) )
            // InternalClassroomDsl.g:2347:2: ( rule__ScheduleSlot__DayAssignment_1 )
            {
             before(grammarAccess.getScheduleSlotAccess().getDayAssignment_1()); 
            // InternalClassroomDsl.g:2348:2: ( rule__ScheduleSlot__DayAssignment_1 )
            // InternalClassroomDsl.g:2348:3: rule__ScheduleSlot__DayAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__DayAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getScheduleSlotAccess().getDayAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__1__Impl"


    // $ANTLR start "rule__ScheduleSlot__Group__2"
    // InternalClassroomDsl.g:2356:1: rule__ScheduleSlot__Group__2 : rule__ScheduleSlot__Group__2__Impl rule__ScheduleSlot__Group__3 ;
    public final void rule__ScheduleSlot__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2360:1: ( rule__ScheduleSlot__Group__2__Impl rule__ScheduleSlot__Group__3 )
            // InternalClassroomDsl.g:2361:2: rule__ScheduleSlot__Group__2__Impl rule__ScheduleSlot__Group__3
            {
            pushFollow(FOLLOW_9);
            rule__ScheduleSlot__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__2"


    // $ANTLR start "rule__ScheduleSlot__Group__2__Impl"
    // InternalClassroomDsl.g:2368:1: rule__ScheduleSlot__Group__2__Impl : ( 'from' ) ;
    public final void rule__ScheduleSlot__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2372:1: ( ( 'from' ) )
            // InternalClassroomDsl.g:2373:1: ( 'from' )
            {
            // InternalClassroomDsl.g:2373:1: ( 'from' )
            // InternalClassroomDsl.g:2374:2: 'from'
            {
             before(grammarAccess.getScheduleSlotAccess().getFromKeyword_2()); 
            match(input,51,FOLLOW_2); 
             after(grammarAccess.getScheduleSlotAccess().getFromKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__2__Impl"


    // $ANTLR start "rule__ScheduleSlot__Group__3"
    // InternalClassroomDsl.g:2383:1: rule__ScheduleSlot__Group__3 : rule__ScheduleSlot__Group__3__Impl rule__ScheduleSlot__Group__4 ;
    public final void rule__ScheduleSlot__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2387:1: ( rule__ScheduleSlot__Group__3__Impl rule__ScheduleSlot__Group__4 )
            // InternalClassroomDsl.g:2388:2: rule__ScheduleSlot__Group__3__Impl rule__ScheduleSlot__Group__4
            {
            pushFollow(FOLLOW_26);
            rule__ScheduleSlot__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__3"


    // $ANTLR start "rule__ScheduleSlot__Group__3__Impl"
    // InternalClassroomDsl.g:2395:1: rule__ScheduleSlot__Group__3__Impl : ( ( rule__ScheduleSlot__StartMinuteAssignment_3 ) ) ;
    public final void rule__ScheduleSlot__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2399:1: ( ( ( rule__ScheduleSlot__StartMinuteAssignment_3 ) ) )
            // InternalClassroomDsl.g:2400:1: ( ( rule__ScheduleSlot__StartMinuteAssignment_3 ) )
            {
            // InternalClassroomDsl.g:2400:1: ( ( rule__ScheduleSlot__StartMinuteAssignment_3 ) )
            // InternalClassroomDsl.g:2401:2: ( rule__ScheduleSlot__StartMinuteAssignment_3 )
            {
             before(grammarAccess.getScheduleSlotAccess().getStartMinuteAssignment_3()); 
            // InternalClassroomDsl.g:2402:2: ( rule__ScheduleSlot__StartMinuteAssignment_3 )
            // InternalClassroomDsl.g:2402:3: rule__ScheduleSlot__StartMinuteAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__StartMinuteAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getScheduleSlotAccess().getStartMinuteAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__3__Impl"


    // $ANTLR start "rule__ScheduleSlot__Group__4"
    // InternalClassroomDsl.g:2410:1: rule__ScheduleSlot__Group__4 : rule__ScheduleSlot__Group__4__Impl rule__ScheduleSlot__Group__5 ;
    public final void rule__ScheduleSlot__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2414:1: ( rule__ScheduleSlot__Group__4__Impl rule__ScheduleSlot__Group__5 )
            // InternalClassroomDsl.g:2415:2: rule__ScheduleSlot__Group__4__Impl rule__ScheduleSlot__Group__5
            {
            pushFollow(FOLLOW_9);
            rule__ScheduleSlot__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__4"


    // $ANTLR start "rule__ScheduleSlot__Group__4__Impl"
    // InternalClassroomDsl.g:2422:1: rule__ScheduleSlot__Group__4__Impl : ( 'to' ) ;
    public final void rule__ScheduleSlot__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2426:1: ( ( 'to' ) )
            // InternalClassroomDsl.g:2427:1: ( 'to' )
            {
            // InternalClassroomDsl.g:2427:1: ( 'to' )
            // InternalClassroomDsl.g:2428:2: 'to'
            {
             before(grammarAccess.getScheduleSlotAccess().getToKeyword_4()); 
            match(input,52,FOLLOW_2); 
             after(grammarAccess.getScheduleSlotAccess().getToKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__4__Impl"


    // $ANTLR start "rule__ScheduleSlot__Group__5"
    // InternalClassroomDsl.g:2437:1: rule__ScheduleSlot__Group__5 : rule__ScheduleSlot__Group__5__Impl rule__ScheduleSlot__Group__6 ;
    public final void rule__ScheduleSlot__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2441:1: ( rule__ScheduleSlot__Group__5__Impl rule__ScheduleSlot__Group__6 )
            // InternalClassroomDsl.g:2442:2: rule__ScheduleSlot__Group__5__Impl rule__ScheduleSlot__Group__6
            {
            pushFollow(FOLLOW_27);
            rule__ScheduleSlot__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__5"


    // $ANTLR start "rule__ScheduleSlot__Group__5__Impl"
    // InternalClassroomDsl.g:2449:1: rule__ScheduleSlot__Group__5__Impl : ( ( rule__ScheduleSlot__EndMinuteAssignment_5 ) ) ;
    public final void rule__ScheduleSlot__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2453:1: ( ( ( rule__ScheduleSlot__EndMinuteAssignment_5 ) ) )
            // InternalClassroomDsl.g:2454:1: ( ( rule__ScheduleSlot__EndMinuteAssignment_5 ) )
            {
            // InternalClassroomDsl.g:2454:1: ( ( rule__ScheduleSlot__EndMinuteAssignment_5 ) )
            // InternalClassroomDsl.g:2455:2: ( rule__ScheduleSlot__EndMinuteAssignment_5 )
            {
             before(grammarAccess.getScheduleSlotAccess().getEndMinuteAssignment_5()); 
            // InternalClassroomDsl.g:2456:2: ( rule__ScheduleSlot__EndMinuteAssignment_5 )
            // InternalClassroomDsl.g:2456:3: rule__ScheduleSlot__EndMinuteAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__EndMinuteAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getScheduleSlotAccess().getEndMinuteAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__5__Impl"


    // $ANTLR start "rule__ScheduleSlot__Group__6"
    // InternalClassroomDsl.g:2464:1: rule__ScheduleSlot__Group__6 : rule__ScheduleSlot__Group__6__Impl rule__ScheduleSlot__Group__7 ;
    public final void rule__ScheduleSlot__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2468:1: ( rule__ScheduleSlot__Group__6__Impl rule__ScheduleSlot__Group__7 )
            // InternalClassroomDsl.g:2469:2: rule__ScheduleSlot__Group__6__Impl rule__ScheduleSlot__Group__7
            {
            pushFollow(FOLLOW_7);
            rule__ScheduleSlot__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__6"


    // $ANTLR start "rule__ScheduleSlot__Group__6__Impl"
    // InternalClassroomDsl.g:2476:1: rule__ScheduleSlot__Group__6__Impl : ( 'in' ) ;
    public final void rule__ScheduleSlot__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2480:1: ( ( 'in' ) )
            // InternalClassroomDsl.g:2481:1: ( 'in' )
            {
            // InternalClassroomDsl.g:2481:1: ( 'in' )
            // InternalClassroomDsl.g:2482:2: 'in'
            {
             before(grammarAccess.getScheduleSlotAccess().getInKeyword_6()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getScheduleSlotAccess().getInKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__6__Impl"


    // $ANTLR start "rule__ScheduleSlot__Group__7"
    // InternalClassroomDsl.g:2491:1: rule__ScheduleSlot__Group__7 : rule__ScheduleSlot__Group__7__Impl ;
    public final void rule__ScheduleSlot__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2495:1: ( rule__ScheduleSlot__Group__7__Impl )
            // InternalClassroomDsl.g:2496:2: rule__ScheduleSlot__Group__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__Group__7__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__7"


    // $ANTLR start "rule__ScheduleSlot__Group__7__Impl"
    // InternalClassroomDsl.g:2502:1: rule__ScheduleSlot__Group__7__Impl : ( ( rule__ScheduleSlot__ClassroomAssignment_7 ) ) ;
    public final void rule__ScheduleSlot__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2506:1: ( ( ( rule__ScheduleSlot__ClassroomAssignment_7 ) ) )
            // InternalClassroomDsl.g:2507:1: ( ( rule__ScheduleSlot__ClassroomAssignment_7 ) )
            {
            // InternalClassroomDsl.g:2507:1: ( ( rule__ScheduleSlot__ClassroomAssignment_7 ) )
            // InternalClassroomDsl.g:2508:2: ( rule__ScheduleSlot__ClassroomAssignment_7 )
            {
             before(grammarAccess.getScheduleSlotAccess().getClassroomAssignment_7()); 
            // InternalClassroomDsl.g:2509:2: ( rule__ScheduleSlot__ClassroomAssignment_7 )
            // InternalClassroomDsl.g:2509:3: rule__ScheduleSlot__ClassroomAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__ScheduleSlot__ClassroomAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getScheduleSlotAccess().getClassroomAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__Group__7__Impl"


    // $ANTLR start "rule__AutomationRule__Group__0"
    // InternalClassroomDsl.g:2518:1: rule__AutomationRule__Group__0 : rule__AutomationRule__Group__0__Impl rule__AutomationRule__Group__1 ;
    public final void rule__AutomationRule__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2522:1: ( rule__AutomationRule__Group__0__Impl rule__AutomationRule__Group__1 )
            // InternalClassroomDsl.g:2523:2: rule__AutomationRule__Group__0__Impl rule__AutomationRule__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__AutomationRule__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__0"


    // $ANTLR start "rule__AutomationRule__Group__0__Impl"
    // InternalClassroomDsl.g:2530:1: rule__AutomationRule__Group__0__Impl : ( 'rule' ) ;
    public final void rule__AutomationRule__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2534:1: ( ( 'rule' ) )
            // InternalClassroomDsl.g:2535:1: ( 'rule' )
            {
            // InternalClassroomDsl.g:2535:1: ( 'rule' )
            // InternalClassroomDsl.g:2536:2: 'rule'
            {
             before(grammarAccess.getAutomationRuleAccess().getRuleKeyword_0()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getAutomationRuleAccess().getRuleKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__0__Impl"


    // $ANTLR start "rule__AutomationRule__Group__1"
    // InternalClassroomDsl.g:2545:1: rule__AutomationRule__Group__1 : rule__AutomationRule__Group__1__Impl rule__AutomationRule__Group__2 ;
    public final void rule__AutomationRule__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2549:1: ( rule__AutomationRule__Group__1__Impl rule__AutomationRule__Group__2 )
            // InternalClassroomDsl.g:2550:2: rule__AutomationRule__Group__1__Impl rule__AutomationRule__Group__2
            {
            pushFollow(FOLLOW_28);
            rule__AutomationRule__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__1"


    // $ANTLR start "rule__AutomationRule__Group__1__Impl"
    // InternalClassroomDsl.g:2557:1: rule__AutomationRule__Group__1__Impl : ( ( rule__AutomationRule__NameAssignment_1 ) ) ;
    public final void rule__AutomationRule__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2561:1: ( ( ( rule__AutomationRule__NameAssignment_1 ) ) )
            // InternalClassroomDsl.g:2562:1: ( ( rule__AutomationRule__NameAssignment_1 ) )
            {
            // InternalClassroomDsl.g:2562:1: ( ( rule__AutomationRule__NameAssignment_1 ) )
            // InternalClassroomDsl.g:2563:2: ( rule__AutomationRule__NameAssignment_1 )
            {
             before(grammarAccess.getAutomationRuleAccess().getNameAssignment_1()); 
            // InternalClassroomDsl.g:2564:2: ( rule__AutomationRule__NameAssignment_1 )
            // InternalClassroomDsl.g:2564:3: rule__AutomationRule__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__AutomationRule__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getAutomationRuleAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__1__Impl"


    // $ANTLR start "rule__AutomationRule__Group__2"
    // InternalClassroomDsl.g:2572:1: rule__AutomationRule__Group__2 : rule__AutomationRule__Group__2__Impl rule__AutomationRule__Group__3 ;
    public final void rule__AutomationRule__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2576:1: ( rule__AutomationRule__Group__2__Impl rule__AutomationRule__Group__3 )
            // InternalClassroomDsl.g:2577:2: rule__AutomationRule__Group__2__Impl rule__AutomationRule__Group__3
            {
            pushFollow(FOLLOW_7);
            rule__AutomationRule__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__2"


    // $ANTLR start "rule__AutomationRule__Group__2__Impl"
    // InternalClassroomDsl.g:2584:1: rule__AutomationRule__Group__2__Impl : ( 'for' ) ;
    public final void rule__AutomationRule__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2588:1: ( ( 'for' ) )
            // InternalClassroomDsl.g:2589:1: ( 'for' )
            {
            // InternalClassroomDsl.g:2589:1: ( 'for' )
            // InternalClassroomDsl.g:2590:2: 'for'
            {
             before(grammarAccess.getAutomationRuleAccess().getForKeyword_2()); 
            match(input,55,FOLLOW_2); 
             after(grammarAccess.getAutomationRuleAccess().getForKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__2__Impl"


    // $ANTLR start "rule__AutomationRule__Group__3"
    // InternalClassroomDsl.g:2599:1: rule__AutomationRule__Group__3 : rule__AutomationRule__Group__3__Impl rule__AutomationRule__Group__4 ;
    public final void rule__AutomationRule__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2603:1: ( rule__AutomationRule__Group__3__Impl rule__AutomationRule__Group__4 )
            // InternalClassroomDsl.g:2604:2: rule__AutomationRule__Group__3__Impl rule__AutomationRule__Group__4
            {
            pushFollow(FOLLOW_4);
            rule__AutomationRule__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__3"


    // $ANTLR start "rule__AutomationRule__Group__3__Impl"
    // InternalClassroomDsl.g:2611:1: rule__AutomationRule__Group__3__Impl : ( ( rule__AutomationRule__ClassroomAssignment_3 ) ) ;
    public final void rule__AutomationRule__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2615:1: ( ( ( rule__AutomationRule__ClassroomAssignment_3 ) ) )
            // InternalClassroomDsl.g:2616:1: ( ( rule__AutomationRule__ClassroomAssignment_3 ) )
            {
            // InternalClassroomDsl.g:2616:1: ( ( rule__AutomationRule__ClassroomAssignment_3 ) )
            // InternalClassroomDsl.g:2617:2: ( rule__AutomationRule__ClassroomAssignment_3 )
            {
             before(grammarAccess.getAutomationRuleAccess().getClassroomAssignment_3()); 
            // InternalClassroomDsl.g:2618:2: ( rule__AutomationRule__ClassroomAssignment_3 )
            // InternalClassroomDsl.g:2618:3: rule__AutomationRule__ClassroomAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__AutomationRule__ClassroomAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getAutomationRuleAccess().getClassroomAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__3__Impl"


    // $ANTLR start "rule__AutomationRule__Group__4"
    // InternalClassroomDsl.g:2626:1: rule__AutomationRule__Group__4 : rule__AutomationRule__Group__4__Impl rule__AutomationRule__Group__5 ;
    public final void rule__AutomationRule__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2630:1: ( rule__AutomationRule__Group__4__Impl rule__AutomationRule__Group__5 )
            // InternalClassroomDsl.g:2631:2: rule__AutomationRule__Group__4__Impl rule__AutomationRule__Group__5
            {
            pushFollow(FOLLOW_29);
            rule__AutomationRule__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__4"


    // $ANTLR start "rule__AutomationRule__Group__4__Impl"
    // InternalClassroomDsl.g:2638:1: rule__AutomationRule__Group__4__Impl : ( '{' ) ;
    public final void rule__AutomationRule__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2642:1: ( ( '{' ) )
            // InternalClassroomDsl.g:2643:1: ( '{' )
            {
            // InternalClassroomDsl.g:2643:1: ( '{' )
            // InternalClassroomDsl.g:2644:2: '{'
            {
             before(grammarAccess.getAutomationRuleAccess().getLeftCurlyBracketKeyword_4()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getAutomationRuleAccess().getLeftCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__4__Impl"


    // $ANTLR start "rule__AutomationRule__Group__5"
    // InternalClassroomDsl.g:2653:1: rule__AutomationRule__Group__5 : rule__AutomationRule__Group__5__Impl rule__AutomationRule__Group__6 ;
    public final void rule__AutomationRule__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2657:1: ( rule__AutomationRule__Group__5__Impl rule__AutomationRule__Group__6 )
            // InternalClassroomDsl.g:2658:2: rule__AutomationRule__Group__5__Impl rule__AutomationRule__Group__6
            {
            pushFollow(FOLLOW_29);
            rule__AutomationRule__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__5"


    // $ANTLR start "rule__AutomationRule__Group__5__Impl"
    // InternalClassroomDsl.g:2665:1: rule__AutomationRule__Group__5__Impl : ( ( rule__AutomationRule__Group_5__0 )? ) ;
    public final void rule__AutomationRule__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2669:1: ( ( ( rule__AutomationRule__Group_5__0 )? ) )
            // InternalClassroomDsl.g:2670:1: ( ( rule__AutomationRule__Group_5__0 )? )
            {
            // InternalClassroomDsl.g:2670:1: ( ( rule__AutomationRule__Group_5__0 )? )
            // InternalClassroomDsl.g:2671:2: ( rule__AutomationRule__Group_5__0 )?
            {
             before(grammarAccess.getAutomationRuleAccess().getGroup_5()); 
            // InternalClassroomDsl.g:2672:2: ( rule__AutomationRule__Group_5__0 )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==56) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalClassroomDsl.g:2672:3: rule__AutomationRule__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__AutomationRule__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAutomationRuleAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__5__Impl"


    // $ANTLR start "rule__AutomationRule__Group__6"
    // InternalClassroomDsl.g:2680:1: rule__AutomationRule__Group__6 : rule__AutomationRule__Group__6__Impl rule__AutomationRule__Group__7 ;
    public final void rule__AutomationRule__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2684:1: ( rule__AutomationRule__Group__6__Impl rule__AutomationRule__Group__7 )
            // InternalClassroomDsl.g:2685:2: rule__AutomationRule__Group__6__Impl rule__AutomationRule__Group__7
            {
            pushFollow(FOLLOW_29);
            rule__AutomationRule__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__6"


    // $ANTLR start "rule__AutomationRule__Group__6__Impl"
    // InternalClassroomDsl.g:2692:1: rule__AutomationRule__Group__6__Impl : ( ( rule__AutomationRule__Group_6__0 )? ) ;
    public final void rule__AutomationRule__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2696:1: ( ( ( rule__AutomationRule__Group_6__0 )? ) )
            // InternalClassroomDsl.g:2697:1: ( ( rule__AutomationRule__Group_6__0 )? )
            {
            // InternalClassroomDsl.g:2697:1: ( ( rule__AutomationRule__Group_6__0 )? )
            // InternalClassroomDsl.g:2698:2: ( rule__AutomationRule__Group_6__0 )?
            {
             before(grammarAccess.getAutomationRuleAccess().getGroup_6()); 
            // InternalClassroomDsl.g:2699:2: ( rule__AutomationRule__Group_6__0 )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==58) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalClassroomDsl.g:2699:3: rule__AutomationRule__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__AutomationRule__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAutomationRuleAccess().getGroup_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__6__Impl"


    // $ANTLR start "rule__AutomationRule__Group__7"
    // InternalClassroomDsl.g:2707:1: rule__AutomationRule__Group__7 : rule__AutomationRule__Group__7__Impl ;
    public final void rule__AutomationRule__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2711:1: ( rule__AutomationRule__Group__7__Impl )
            // InternalClassroomDsl.g:2712:2: rule__AutomationRule__Group__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group__7__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__7"


    // $ANTLR start "rule__AutomationRule__Group__7__Impl"
    // InternalClassroomDsl.g:2718:1: rule__AutomationRule__Group__7__Impl : ( '}' ) ;
    public final void rule__AutomationRule__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2722:1: ( ( '}' ) )
            // InternalClassroomDsl.g:2723:1: ( '}' )
            {
            // InternalClassroomDsl.g:2723:1: ( '}' )
            // InternalClassroomDsl.g:2724:2: '}'
            {
             before(grammarAccess.getAutomationRuleAccess().getRightCurlyBracketKeyword_7()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getAutomationRuleAccess().getRightCurlyBracketKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group__7__Impl"


    // $ANTLR start "rule__AutomationRule__Group_5__0"
    // InternalClassroomDsl.g:2734:1: rule__AutomationRule__Group_5__0 : rule__AutomationRule__Group_5__0__Impl rule__AutomationRule__Group_5__1 ;
    public final void rule__AutomationRule__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2738:1: ( rule__AutomationRule__Group_5__0__Impl rule__AutomationRule__Group_5__1 )
            // InternalClassroomDsl.g:2739:2: rule__AutomationRule__Group_5__0__Impl rule__AutomationRule__Group_5__1
            {
            pushFollow(FOLLOW_30);
            rule__AutomationRule__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5__0"


    // $ANTLR start "rule__AutomationRule__Group_5__0__Impl"
    // InternalClassroomDsl.g:2746:1: rule__AutomationRule__Group_5__0__Impl : ( 'when' ) ;
    public final void rule__AutomationRule__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2750:1: ( ( 'when' ) )
            // InternalClassroomDsl.g:2751:1: ( 'when' )
            {
            // InternalClassroomDsl.g:2751:1: ( 'when' )
            // InternalClassroomDsl.g:2752:2: 'when'
            {
             before(grammarAccess.getAutomationRuleAccess().getWhenKeyword_5_0()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getAutomationRuleAccess().getWhenKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5__0__Impl"


    // $ANTLR start "rule__AutomationRule__Group_5__1"
    // InternalClassroomDsl.g:2761:1: rule__AutomationRule__Group_5__1 : rule__AutomationRule__Group_5__1__Impl rule__AutomationRule__Group_5__2 ;
    public final void rule__AutomationRule__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2765:1: ( rule__AutomationRule__Group_5__1__Impl rule__AutomationRule__Group_5__2 )
            // InternalClassroomDsl.g:2766:2: rule__AutomationRule__Group_5__1__Impl rule__AutomationRule__Group_5__2
            {
            pushFollow(FOLLOW_31);
            rule__AutomationRule__Group_5__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group_5__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5__1"


    // $ANTLR start "rule__AutomationRule__Group_5__1__Impl"
    // InternalClassroomDsl.g:2773:1: rule__AutomationRule__Group_5__1__Impl : ( ( rule__AutomationRule__ConditionsAssignment_5_1 ) ) ;
    public final void rule__AutomationRule__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2777:1: ( ( ( rule__AutomationRule__ConditionsAssignment_5_1 ) ) )
            // InternalClassroomDsl.g:2778:1: ( ( rule__AutomationRule__ConditionsAssignment_5_1 ) )
            {
            // InternalClassroomDsl.g:2778:1: ( ( rule__AutomationRule__ConditionsAssignment_5_1 ) )
            // InternalClassroomDsl.g:2779:2: ( rule__AutomationRule__ConditionsAssignment_5_1 )
            {
             before(grammarAccess.getAutomationRuleAccess().getConditionsAssignment_5_1()); 
            // InternalClassroomDsl.g:2780:2: ( rule__AutomationRule__ConditionsAssignment_5_1 )
            // InternalClassroomDsl.g:2780:3: rule__AutomationRule__ConditionsAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__AutomationRule__ConditionsAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getAutomationRuleAccess().getConditionsAssignment_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5__1__Impl"


    // $ANTLR start "rule__AutomationRule__Group_5__2"
    // InternalClassroomDsl.g:2788:1: rule__AutomationRule__Group_5__2 : rule__AutomationRule__Group_5__2__Impl ;
    public final void rule__AutomationRule__Group_5__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2792:1: ( rule__AutomationRule__Group_5__2__Impl )
            // InternalClassroomDsl.g:2793:2: rule__AutomationRule__Group_5__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group_5__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5__2"


    // $ANTLR start "rule__AutomationRule__Group_5__2__Impl"
    // InternalClassroomDsl.g:2799:1: rule__AutomationRule__Group_5__2__Impl : ( ( rule__AutomationRule__Group_5_2__0 )* ) ;
    public final void rule__AutomationRule__Group_5__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2803:1: ( ( ( rule__AutomationRule__Group_5_2__0 )* ) )
            // InternalClassroomDsl.g:2804:1: ( ( rule__AutomationRule__Group_5_2__0 )* )
            {
            // InternalClassroomDsl.g:2804:1: ( ( rule__AutomationRule__Group_5_2__0 )* )
            // InternalClassroomDsl.g:2805:2: ( rule__AutomationRule__Group_5_2__0 )*
            {
             before(grammarAccess.getAutomationRuleAccess().getGroup_5_2()); 
            // InternalClassroomDsl.g:2806:2: ( rule__AutomationRule__Group_5_2__0 )*
            loop22:
            do {
                int alt22=2;
                int LA22_0 = input.LA(1);

                if ( (LA22_0==57) ) {
                    alt22=1;
                }


                switch (alt22) {
            	case 1 :
            	    // InternalClassroomDsl.g:2806:3: rule__AutomationRule__Group_5_2__0
            	    {
            	    pushFollow(FOLLOW_32);
            	    rule__AutomationRule__Group_5_2__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop22;
                }
            } while (true);

             after(grammarAccess.getAutomationRuleAccess().getGroup_5_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5__2__Impl"


    // $ANTLR start "rule__AutomationRule__Group_5_2__0"
    // InternalClassroomDsl.g:2815:1: rule__AutomationRule__Group_5_2__0 : rule__AutomationRule__Group_5_2__0__Impl rule__AutomationRule__Group_5_2__1 ;
    public final void rule__AutomationRule__Group_5_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2819:1: ( rule__AutomationRule__Group_5_2__0__Impl rule__AutomationRule__Group_5_2__1 )
            // InternalClassroomDsl.g:2820:2: rule__AutomationRule__Group_5_2__0__Impl rule__AutomationRule__Group_5_2__1
            {
            pushFollow(FOLLOW_30);
            rule__AutomationRule__Group_5_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group_5_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5_2__0"


    // $ANTLR start "rule__AutomationRule__Group_5_2__0__Impl"
    // InternalClassroomDsl.g:2827:1: rule__AutomationRule__Group_5_2__0__Impl : ( 'and' ) ;
    public final void rule__AutomationRule__Group_5_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2831:1: ( ( 'and' ) )
            // InternalClassroomDsl.g:2832:1: ( 'and' )
            {
            // InternalClassroomDsl.g:2832:1: ( 'and' )
            // InternalClassroomDsl.g:2833:2: 'and'
            {
             before(grammarAccess.getAutomationRuleAccess().getAndKeyword_5_2_0()); 
            match(input,57,FOLLOW_2); 
             after(grammarAccess.getAutomationRuleAccess().getAndKeyword_5_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5_2__0__Impl"


    // $ANTLR start "rule__AutomationRule__Group_5_2__1"
    // InternalClassroomDsl.g:2842:1: rule__AutomationRule__Group_5_2__1 : rule__AutomationRule__Group_5_2__1__Impl ;
    public final void rule__AutomationRule__Group_5_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2846:1: ( rule__AutomationRule__Group_5_2__1__Impl )
            // InternalClassroomDsl.g:2847:2: rule__AutomationRule__Group_5_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group_5_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5_2__1"


    // $ANTLR start "rule__AutomationRule__Group_5_2__1__Impl"
    // InternalClassroomDsl.g:2853:1: rule__AutomationRule__Group_5_2__1__Impl : ( ( rule__AutomationRule__ConditionsAssignment_5_2_1 ) ) ;
    public final void rule__AutomationRule__Group_5_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2857:1: ( ( ( rule__AutomationRule__ConditionsAssignment_5_2_1 ) ) )
            // InternalClassroomDsl.g:2858:1: ( ( rule__AutomationRule__ConditionsAssignment_5_2_1 ) )
            {
            // InternalClassroomDsl.g:2858:1: ( ( rule__AutomationRule__ConditionsAssignment_5_2_1 ) )
            // InternalClassroomDsl.g:2859:2: ( rule__AutomationRule__ConditionsAssignment_5_2_1 )
            {
             before(grammarAccess.getAutomationRuleAccess().getConditionsAssignment_5_2_1()); 
            // InternalClassroomDsl.g:2860:2: ( rule__AutomationRule__ConditionsAssignment_5_2_1 )
            // InternalClassroomDsl.g:2860:3: rule__AutomationRule__ConditionsAssignment_5_2_1
            {
            pushFollow(FOLLOW_2);
            rule__AutomationRule__ConditionsAssignment_5_2_1();

            state._fsp--;


            }

             after(grammarAccess.getAutomationRuleAccess().getConditionsAssignment_5_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_5_2__1__Impl"


    // $ANTLR start "rule__AutomationRule__Group_6__0"
    // InternalClassroomDsl.g:2869:1: rule__AutomationRule__Group_6__0 : rule__AutomationRule__Group_6__0__Impl rule__AutomationRule__Group_6__1 ;
    public final void rule__AutomationRule__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2873:1: ( rule__AutomationRule__Group_6__0__Impl rule__AutomationRule__Group_6__1 )
            // InternalClassroomDsl.g:2874:2: rule__AutomationRule__Group_6__0__Impl rule__AutomationRule__Group_6__1
            {
            pushFollow(FOLLOW_33);
            rule__AutomationRule__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group_6__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_6__0"


    // $ANTLR start "rule__AutomationRule__Group_6__0__Impl"
    // InternalClassroomDsl.g:2881:1: rule__AutomationRule__Group_6__0__Impl : ( 'then' ) ;
    public final void rule__AutomationRule__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2885:1: ( ( 'then' ) )
            // InternalClassroomDsl.g:2886:1: ( 'then' )
            {
            // InternalClassroomDsl.g:2886:1: ( 'then' )
            // InternalClassroomDsl.g:2887:2: 'then'
            {
             before(grammarAccess.getAutomationRuleAccess().getThenKeyword_6_0()); 
            match(input,58,FOLLOW_2); 
             after(grammarAccess.getAutomationRuleAccess().getThenKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_6__0__Impl"


    // $ANTLR start "rule__AutomationRule__Group_6__1"
    // InternalClassroomDsl.g:2896:1: rule__AutomationRule__Group_6__1 : rule__AutomationRule__Group_6__1__Impl ;
    public final void rule__AutomationRule__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2900:1: ( rule__AutomationRule__Group_6__1__Impl )
            // InternalClassroomDsl.g:2901:2: rule__AutomationRule__Group_6__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AutomationRule__Group_6__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_6__1"


    // $ANTLR start "rule__AutomationRule__Group_6__1__Impl"
    // InternalClassroomDsl.g:2907:1: rule__AutomationRule__Group_6__1__Impl : ( ( rule__AutomationRule__ActionsAssignment_6_1 )* ) ;
    public final void rule__AutomationRule__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2911:1: ( ( ( rule__AutomationRule__ActionsAssignment_6_1 )* ) )
            // InternalClassroomDsl.g:2912:1: ( ( rule__AutomationRule__ActionsAssignment_6_1 )* )
            {
            // InternalClassroomDsl.g:2912:1: ( ( rule__AutomationRule__ActionsAssignment_6_1 )* )
            // InternalClassroomDsl.g:2913:2: ( rule__AutomationRule__ActionsAssignment_6_1 )*
            {
             before(grammarAccess.getAutomationRuleAccess().getActionsAssignment_6_1()); 
            // InternalClassroomDsl.g:2914:2: ( rule__AutomationRule__ActionsAssignment_6_1 )*
            loop23:
            do {
                int alt23=2;
                int LA23_0 = input.LA(1);

                if ( ((LA23_0>=59 && LA23_0<=61)) ) {
                    alt23=1;
                }


                switch (alt23) {
            	case 1 :
            	    // InternalClassroomDsl.g:2914:3: rule__AutomationRule__ActionsAssignment_6_1
            	    {
            	    pushFollow(FOLLOW_34);
            	    rule__AutomationRule__ActionsAssignment_6_1();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop23;
                }
            } while (true);

             after(grammarAccess.getAutomationRuleAccess().getActionsAssignment_6_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__Group_6__1__Impl"


    // $ANTLR start "rule__Condition__Group__0"
    // InternalClassroomDsl.g:2923:1: rule__Condition__Group__0 : rule__Condition__Group__0__Impl rule__Condition__Group__1 ;
    public final void rule__Condition__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2927:1: ( rule__Condition__Group__0__Impl rule__Condition__Group__1 )
            // InternalClassroomDsl.g:2928:2: rule__Condition__Group__0__Impl rule__Condition__Group__1
            {
            pushFollow(FOLLOW_35);
            rule__Condition__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Condition__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group__0"


    // $ANTLR start "rule__Condition__Group__0__Impl"
    // InternalClassroomDsl.g:2935:1: rule__Condition__Group__0__Impl : ( ( rule__Condition__MetricAssignment_0 ) ) ;
    public final void rule__Condition__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2939:1: ( ( ( rule__Condition__MetricAssignment_0 ) ) )
            // InternalClassroomDsl.g:2940:1: ( ( rule__Condition__MetricAssignment_0 ) )
            {
            // InternalClassroomDsl.g:2940:1: ( ( rule__Condition__MetricAssignment_0 ) )
            // InternalClassroomDsl.g:2941:2: ( rule__Condition__MetricAssignment_0 )
            {
             before(grammarAccess.getConditionAccess().getMetricAssignment_0()); 
            // InternalClassroomDsl.g:2942:2: ( rule__Condition__MetricAssignment_0 )
            // InternalClassroomDsl.g:2942:3: rule__Condition__MetricAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__Condition__MetricAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getConditionAccess().getMetricAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group__0__Impl"


    // $ANTLR start "rule__Condition__Group__1"
    // InternalClassroomDsl.g:2950:1: rule__Condition__Group__1 : rule__Condition__Group__1__Impl rule__Condition__Group__2 ;
    public final void rule__Condition__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2954:1: ( rule__Condition__Group__1__Impl rule__Condition__Group__2 )
            // InternalClassroomDsl.g:2955:2: rule__Condition__Group__1__Impl rule__Condition__Group__2
            {
            pushFollow(FOLLOW_9);
            rule__Condition__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Condition__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group__1"


    // $ANTLR start "rule__Condition__Group__1__Impl"
    // InternalClassroomDsl.g:2962:1: rule__Condition__Group__1__Impl : ( ( rule__Condition__OperatorAssignment_1 ) ) ;
    public final void rule__Condition__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2966:1: ( ( ( rule__Condition__OperatorAssignment_1 ) ) )
            // InternalClassroomDsl.g:2967:1: ( ( rule__Condition__OperatorAssignment_1 ) )
            {
            // InternalClassroomDsl.g:2967:1: ( ( rule__Condition__OperatorAssignment_1 ) )
            // InternalClassroomDsl.g:2968:2: ( rule__Condition__OperatorAssignment_1 )
            {
             before(grammarAccess.getConditionAccess().getOperatorAssignment_1()); 
            // InternalClassroomDsl.g:2969:2: ( rule__Condition__OperatorAssignment_1 )
            // InternalClassroomDsl.g:2969:3: rule__Condition__OperatorAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Condition__OperatorAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getConditionAccess().getOperatorAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group__1__Impl"


    // $ANTLR start "rule__Condition__Group__2"
    // InternalClassroomDsl.g:2977:1: rule__Condition__Group__2 : rule__Condition__Group__2__Impl rule__Condition__Group__3 ;
    public final void rule__Condition__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2981:1: ( rule__Condition__Group__2__Impl rule__Condition__Group__3 )
            // InternalClassroomDsl.g:2982:2: rule__Condition__Group__2__Impl rule__Condition__Group__3
            {
            pushFollow(FOLLOW_28);
            rule__Condition__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Condition__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group__2"


    // $ANTLR start "rule__Condition__Group__2__Impl"
    // InternalClassroomDsl.g:2989:1: rule__Condition__Group__2__Impl : ( ( rule__Condition__ThresholdAssignment_2 ) ) ;
    public final void rule__Condition__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:2993:1: ( ( ( rule__Condition__ThresholdAssignment_2 ) ) )
            // InternalClassroomDsl.g:2994:1: ( ( rule__Condition__ThresholdAssignment_2 ) )
            {
            // InternalClassroomDsl.g:2994:1: ( ( rule__Condition__ThresholdAssignment_2 ) )
            // InternalClassroomDsl.g:2995:2: ( rule__Condition__ThresholdAssignment_2 )
            {
             before(grammarAccess.getConditionAccess().getThresholdAssignment_2()); 
            // InternalClassroomDsl.g:2996:2: ( rule__Condition__ThresholdAssignment_2 )
            // InternalClassroomDsl.g:2996:3: rule__Condition__ThresholdAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Condition__ThresholdAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getConditionAccess().getThresholdAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group__2__Impl"


    // $ANTLR start "rule__Condition__Group__3"
    // InternalClassroomDsl.g:3004:1: rule__Condition__Group__3 : rule__Condition__Group__3__Impl ;
    public final void rule__Condition__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3008:1: ( rule__Condition__Group__3__Impl )
            // InternalClassroomDsl.g:3009:2: rule__Condition__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Condition__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group__3"


    // $ANTLR start "rule__Condition__Group__3__Impl"
    // InternalClassroomDsl.g:3015:1: rule__Condition__Group__3__Impl : ( ( rule__Condition__Group_3__0 )? ) ;
    public final void rule__Condition__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3019:1: ( ( ( rule__Condition__Group_3__0 )? ) )
            // InternalClassroomDsl.g:3020:1: ( ( rule__Condition__Group_3__0 )? )
            {
            // InternalClassroomDsl.g:3020:1: ( ( rule__Condition__Group_3__0 )? )
            // InternalClassroomDsl.g:3021:2: ( rule__Condition__Group_3__0 )?
            {
             before(grammarAccess.getConditionAccess().getGroup_3()); 
            // InternalClassroomDsl.g:3022:2: ( rule__Condition__Group_3__0 )?
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==55) ) {
                alt24=1;
            }
            switch (alt24) {
                case 1 :
                    // InternalClassroomDsl.g:3022:3: rule__Condition__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Condition__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getConditionAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group__3__Impl"


    // $ANTLR start "rule__Condition__Group_3__0"
    // InternalClassroomDsl.g:3031:1: rule__Condition__Group_3__0 : rule__Condition__Group_3__0__Impl rule__Condition__Group_3__1 ;
    public final void rule__Condition__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3035:1: ( rule__Condition__Group_3__0__Impl rule__Condition__Group_3__1 )
            // InternalClassroomDsl.g:3036:2: rule__Condition__Group_3__0__Impl rule__Condition__Group_3__1
            {
            pushFollow(FOLLOW_9);
            rule__Condition__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Condition__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group_3__0"


    // $ANTLR start "rule__Condition__Group_3__0__Impl"
    // InternalClassroomDsl.g:3043:1: rule__Condition__Group_3__0__Impl : ( 'for' ) ;
    public final void rule__Condition__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3047:1: ( ( 'for' ) )
            // InternalClassroomDsl.g:3048:1: ( 'for' )
            {
            // InternalClassroomDsl.g:3048:1: ( 'for' )
            // InternalClassroomDsl.g:3049:2: 'for'
            {
             before(grammarAccess.getConditionAccess().getForKeyword_3_0()); 
            match(input,55,FOLLOW_2); 
             after(grammarAccess.getConditionAccess().getForKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group_3__0__Impl"


    // $ANTLR start "rule__Condition__Group_3__1"
    // InternalClassroomDsl.g:3058:1: rule__Condition__Group_3__1 : rule__Condition__Group_3__1__Impl rule__Condition__Group_3__2 ;
    public final void rule__Condition__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3062:1: ( rule__Condition__Group_3__1__Impl rule__Condition__Group_3__2 )
            // InternalClassroomDsl.g:3063:2: rule__Condition__Group_3__1__Impl rule__Condition__Group_3__2
            {
            pushFollow(FOLLOW_20);
            rule__Condition__Group_3__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Condition__Group_3__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group_3__1"


    // $ANTLR start "rule__Condition__Group_3__1__Impl"
    // InternalClassroomDsl.g:3070:1: rule__Condition__Group_3__1__Impl : ( ( rule__Condition__DurationMinutesAssignment_3_1 ) ) ;
    public final void rule__Condition__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3074:1: ( ( ( rule__Condition__DurationMinutesAssignment_3_1 ) ) )
            // InternalClassroomDsl.g:3075:1: ( ( rule__Condition__DurationMinutesAssignment_3_1 ) )
            {
            // InternalClassroomDsl.g:3075:1: ( ( rule__Condition__DurationMinutesAssignment_3_1 ) )
            // InternalClassroomDsl.g:3076:2: ( rule__Condition__DurationMinutesAssignment_3_1 )
            {
             before(grammarAccess.getConditionAccess().getDurationMinutesAssignment_3_1()); 
            // InternalClassroomDsl.g:3077:2: ( rule__Condition__DurationMinutesAssignment_3_1 )
            // InternalClassroomDsl.g:3077:3: rule__Condition__DurationMinutesAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Condition__DurationMinutesAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getConditionAccess().getDurationMinutesAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group_3__1__Impl"


    // $ANTLR start "rule__Condition__Group_3__2"
    // InternalClassroomDsl.g:3085:1: rule__Condition__Group_3__2 : rule__Condition__Group_3__2__Impl ;
    public final void rule__Condition__Group_3__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3089:1: ( rule__Condition__Group_3__2__Impl )
            // InternalClassroomDsl.g:3090:2: rule__Condition__Group_3__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Condition__Group_3__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group_3__2"


    // $ANTLR start "rule__Condition__Group_3__2__Impl"
    // InternalClassroomDsl.g:3096:1: rule__Condition__Group_3__2__Impl : ( 'min' ) ;
    public final void rule__Condition__Group_3__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3100:1: ( ( 'min' ) )
            // InternalClassroomDsl.g:3101:1: ( 'min' )
            {
            // InternalClassroomDsl.g:3101:1: ( 'min' )
            // InternalClassroomDsl.g:3102:2: 'min'
            {
             before(grammarAccess.getConditionAccess().getMinKeyword_3_2()); 
            match(input,47,FOLLOW_2); 
             after(grammarAccess.getConditionAccess().getMinKeyword_3_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__Group_3__2__Impl"


    // $ANTLR start "rule__PowerAction__Group__0"
    // InternalClassroomDsl.g:3112:1: rule__PowerAction__Group__0 : rule__PowerAction__Group__0__Impl rule__PowerAction__Group__1 ;
    public final void rule__PowerAction__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3116:1: ( rule__PowerAction__Group__0__Impl rule__PowerAction__Group__1 )
            // InternalClassroomDsl.g:3117:2: rule__PowerAction__Group__0__Impl rule__PowerAction__Group__1
            {
            pushFollow(FOLLOW_36);
            rule__PowerAction__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PowerAction__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PowerAction__Group__0"


    // $ANTLR start "rule__PowerAction__Group__0__Impl"
    // InternalClassroomDsl.g:3124:1: rule__PowerAction__Group__0__Impl : ( 'power' ) ;
    public final void rule__PowerAction__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3128:1: ( ( 'power' ) )
            // InternalClassroomDsl.g:3129:1: ( 'power' )
            {
            // InternalClassroomDsl.g:3129:1: ( 'power' )
            // InternalClassroomDsl.g:3130:2: 'power'
            {
             before(grammarAccess.getPowerActionAccess().getPowerKeyword_0()); 
            match(input,59,FOLLOW_2); 
             after(grammarAccess.getPowerActionAccess().getPowerKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PowerAction__Group__0__Impl"


    // $ANTLR start "rule__PowerAction__Group__1"
    // InternalClassroomDsl.g:3139:1: rule__PowerAction__Group__1 : rule__PowerAction__Group__1__Impl rule__PowerAction__Group__2 ;
    public final void rule__PowerAction__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3143:1: ( rule__PowerAction__Group__1__Impl rule__PowerAction__Group__2 )
            // InternalClassroomDsl.g:3144:2: rule__PowerAction__Group__1__Impl rule__PowerAction__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__PowerAction__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PowerAction__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PowerAction__Group__1"


    // $ANTLR start "rule__PowerAction__Group__1__Impl"
    // InternalClassroomDsl.g:3151:1: rule__PowerAction__Group__1__Impl : ( ( rule__PowerAction__CommandAssignment_1 ) ) ;
    public final void rule__PowerAction__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3155:1: ( ( ( rule__PowerAction__CommandAssignment_1 ) ) )
            // InternalClassroomDsl.g:3156:1: ( ( rule__PowerAction__CommandAssignment_1 ) )
            {
            // InternalClassroomDsl.g:3156:1: ( ( rule__PowerAction__CommandAssignment_1 ) )
            // InternalClassroomDsl.g:3157:2: ( rule__PowerAction__CommandAssignment_1 )
            {
             before(grammarAccess.getPowerActionAccess().getCommandAssignment_1()); 
            // InternalClassroomDsl.g:3158:2: ( rule__PowerAction__CommandAssignment_1 )
            // InternalClassroomDsl.g:3158:3: rule__PowerAction__CommandAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__PowerAction__CommandAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getPowerActionAccess().getCommandAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PowerAction__Group__1__Impl"


    // $ANTLR start "rule__PowerAction__Group__2"
    // InternalClassroomDsl.g:3166:1: rule__PowerAction__Group__2 : rule__PowerAction__Group__2__Impl ;
    public final void rule__PowerAction__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3170:1: ( rule__PowerAction__Group__2__Impl )
            // InternalClassroomDsl.g:3171:2: rule__PowerAction__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__PowerAction__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PowerAction__Group__2"


    // $ANTLR start "rule__PowerAction__Group__2__Impl"
    // InternalClassroomDsl.g:3177:1: rule__PowerAction__Group__2__Impl : ( ( rule__PowerAction__EquipmentAssignment_2 ) ) ;
    public final void rule__PowerAction__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3181:1: ( ( ( rule__PowerAction__EquipmentAssignment_2 ) ) )
            // InternalClassroomDsl.g:3182:1: ( ( rule__PowerAction__EquipmentAssignment_2 ) )
            {
            // InternalClassroomDsl.g:3182:1: ( ( rule__PowerAction__EquipmentAssignment_2 ) )
            // InternalClassroomDsl.g:3183:2: ( rule__PowerAction__EquipmentAssignment_2 )
            {
             before(grammarAccess.getPowerActionAccess().getEquipmentAssignment_2()); 
            // InternalClassroomDsl.g:3184:2: ( rule__PowerAction__EquipmentAssignment_2 )
            // InternalClassroomDsl.g:3184:3: rule__PowerAction__EquipmentAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__PowerAction__EquipmentAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getPowerActionAccess().getEquipmentAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PowerAction__Group__2__Impl"


    // $ANTLR start "rule__SetHvacModeAction__Group__0"
    // InternalClassroomDsl.g:3193:1: rule__SetHvacModeAction__Group__0 : rule__SetHvacModeAction__Group__0__Impl rule__SetHvacModeAction__Group__1 ;
    public final void rule__SetHvacModeAction__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3197:1: ( rule__SetHvacModeAction__Group__0__Impl rule__SetHvacModeAction__Group__1 )
            // InternalClassroomDsl.g:3198:2: rule__SetHvacModeAction__Group__0__Impl rule__SetHvacModeAction__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__SetHvacModeAction__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetHvacModeAction__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__Group__0"


    // $ANTLR start "rule__SetHvacModeAction__Group__0__Impl"
    // InternalClassroomDsl.g:3205:1: rule__SetHvacModeAction__Group__0__Impl : ( 'set' ) ;
    public final void rule__SetHvacModeAction__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3209:1: ( ( 'set' ) )
            // InternalClassroomDsl.g:3210:1: ( 'set' )
            {
            // InternalClassroomDsl.g:3210:1: ( 'set' )
            // InternalClassroomDsl.g:3211:2: 'set'
            {
             before(grammarAccess.getSetHvacModeActionAccess().getSetKeyword_0()); 
            match(input,60,FOLLOW_2); 
             after(grammarAccess.getSetHvacModeActionAccess().getSetKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__Group__0__Impl"


    // $ANTLR start "rule__SetHvacModeAction__Group__1"
    // InternalClassroomDsl.g:3220:1: rule__SetHvacModeAction__Group__1 : rule__SetHvacModeAction__Group__1__Impl rule__SetHvacModeAction__Group__2 ;
    public final void rule__SetHvacModeAction__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3224:1: ( rule__SetHvacModeAction__Group__1__Impl rule__SetHvacModeAction__Group__2 )
            // InternalClassroomDsl.g:3225:2: rule__SetHvacModeAction__Group__1__Impl rule__SetHvacModeAction__Group__2
            {
            pushFollow(FOLLOW_37);
            rule__SetHvacModeAction__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetHvacModeAction__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__Group__1"


    // $ANTLR start "rule__SetHvacModeAction__Group__1__Impl"
    // InternalClassroomDsl.g:3232:1: rule__SetHvacModeAction__Group__1__Impl : ( ( rule__SetHvacModeAction__EquipmentAssignment_1 ) ) ;
    public final void rule__SetHvacModeAction__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3236:1: ( ( ( rule__SetHvacModeAction__EquipmentAssignment_1 ) ) )
            // InternalClassroomDsl.g:3237:1: ( ( rule__SetHvacModeAction__EquipmentAssignment_1 ) )
            {
            // InternalClassroomDsl.g:3237:1: ( ( rule__SetHvacModeAction__EquipmentAssignment_1 ) )
            // InternalClassroomDsl.g:3238:2: ( rule__SetHvacModeAction__EquipmentAssignment_1 )
            {
             before(grammarAccess.getSetHvacModeActionAccess().getEquipmentAssignment_1()); 
            // InternalClassroomDsl.g:3239:2: ( rule__SetHvacModeAction__EquipmentAssignment_1 )
            // InternalClassroomDsl.g:3239:3: rule__SetHvacModeAction__EquipmentAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__SetHvacModeAction__EquipmentAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSetHvacModeActionAccess().getEquipmentAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__Group__1__Impl"


    // $ANTLR start "rule__SetHvacModeAction__Group__2"
    // InternalClassroomDsl.g:3247:1: rule__SetHvacModeAction__Group__2 : rule__SetHvacModeAction__Group__2__Impl rule__SetHvacModeAction__Group__3 ;
    public final void rule__SetHvacModeAction__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3251:1: ( rule__SetHvacModeAction__Group__2__Impl rule__SetHvacModeAction__Group__3 )
            // InternalClassroomDsl.g:3252:2: rule__SetHvacModeAction__Group__2__Impl rule__SetHvacModeAction__Group__3
            {
            pushFollow(FOLLOW_16);
            rule__SetHvacModeAction__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetHvacModeAction__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__Group__2"


    // $ANTLR start "rule__SetHvacModeAction__Group__2__Impl"
    // InternalClassroomDsl.g:3259:1: rule__SetHvacModeAction__Group__2__Impl : ( 'mode' ) ;
    public final void rule__SetHvacModeAction__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3263:1: ( ( 'mode' ) )
            // InternalClassroomDsl.g:3264:1: ( 'mode' )
            {
            // InternalClassroomDsl.g:3264:1: ( 'mode' )
            // InternalClassroomDsl.g:3265:2: 'mode'
            {
             before(grammarAccess.getSetHvacModeActionAccess().getModeKeyword_2()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getSetHvacModeActionAccess().getModeKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__Group__2__Impl"


    // $ANTLR start "rule__SetHvacModeAction__Group__3"
    // InternalClassroomDsl.g:3274:1: rule__SetHvacModeAction__Group__3 : rule__SetHvacModeAction__Group__3__Impl ;
    public final void rule__SetHvacModeAction__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3278:1: ( rule__SetHvacModeAction__Group__3__Impl )
            // InternalClassroomDsl.g:3279:2: rule__SetHvacModeAction__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SetHvacModeAction__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__Group__3"


    // $ANTLR start "rule__SetHvacModeAction__Group__3__Impl"
    // InternalClassroomDsl.g:3285:1: rule__SetHvacModeAction__Group__3__Impl : ( ( rule__SetHvacModeAction__TargetModeAssignment_3 ) ) ;
    public final void rule__SetHvacModeAction__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3289:1: ( ( ( rule__SetHvacModeAction__TargetModeAssignment_3 ) ) )
            // InternalClassroomDsl.g:3290:1: ( ( rule__SetHvacModeAction__TargetModeAssignment_3 ) )
            {
            // InternalClassroomDsl.g:3290:1: ( ( rule__SetHvacModeAction__TargetModeAssignment_3 ) )
            // InternalClassroomDsl.g:3291:2: ( rule__SetHvacModeAction__TargetModeAssignment_3 )
            {
             before(grammarAccess.getSetHvacModeActionAccess().getTargetModeAssignment_3()); 
            // InternalClassroomDsl.g:3292:2: ( rule__SetHvacModeAction__TargetModeAssignment_3 )
            // InternalClassroomDsl.g:3292:3: rule__SetHvacModeAction__TargetModeAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__SetHvacModeAction__TargetModeAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getSetHvacModeActionAccess().getTargetModeAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__Group__3__Impl"


    // $ANTLR start "rule__NotifyAction__Group__0"
    // InternalClassroomDsl.g:3301:1: rule__NotifyAction__Group__0 : rule__NotifyAction__Group__0__Impl rule__NotifyAction__Group__1 ;
    public final void rule__NotifyAction__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3305:1: ( rule__NotifyAction__Group__0__Impl rule__NotifyAction__Group__1 )
            // InternalClassroomDsl.g:3306:2: rule__NotifyAction__Group__0__Impl rule__NotifyAction__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__NotifyAction__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__NotifyAction__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__NotifyAction__Group__0"


    // $ANTLR start "rule__NotifyAction__Group__0__Impl"
    // InternalClassroomDsl.g:3313:1: rule__NotifyAction__Group__0__Impl : ( 'notify' ) ;
    public final void rule__NotifyAction__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3317:1: ( ( 'notify' ) )
            // InternalClassroomDsl.g:3318:1: ( 'notify' )
            {
            // InternalClassroomDsl.g:3318:1: ( 'notify' )
            // InternalClassroomDsl.g:3319:2: 'notify'
            {
             before(grammarAccess.getNotifyActionAccess().getNotifyKeyword_0()); 
            match(input,61,FOLLOW_2); 
             after(grammarAccess.getNotifyActionAccess().getNotifyKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__NotifyAction__Group__0__Impl"


    // $ANTLR start "rule__NotifyAction__Group__1"
    // InternalClassroomDsl.g:3328:1: rule__NotifyAction__Group__1 : rule__NotifyAction__Group__1__Impl ;
    public final void rule__NotifyAction__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3332:1: ( rule__NotifyAction__Group__1__Impl )
            // InternalClassroomDsl.g:3333:2: rule__NotifyAction__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__NotifyAction__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__NotifyAction__Group__1"


    // $ANTLR start "rule__NotifyAction__Group__1__Impl"
    // InternalClassroomDsl.g:3339:1: rule__NotifyAction__Group__1__Impl : ( ( rule__NotifyAction__MessageAssignment_1 ) ) ;
    public final void rule__NotifyAction__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3343:1: ( ( ( rule__NotifyAction__MessageAssignment_1 ) ) )
            // InternalClassroomDsl.g:3344:1: ( ( rule__NotifyAction__MessageAssignment_1 ) )
            {
            // InternalClassroomDsl.g:3344:1: ( ( rule__NotifyAction__MessageAssignment_1 ) )
            // InternalClassroomDsl.g:3345:2: ( rule__NotifyAction__MessageAssignment_1 )
            {
             before(grammarAccess.getNotifyActionAccess().getMessageAssignment_1()); 
            // InternalClassroomDsl.g:3346:2: ( rule__NotifyAction__MessageAssignment_1 )
            // InternalClassroomDsl.g:3346:3: rule__NotifyAction__MessageAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__NotifyAction__MessageAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getNotifyActionAccess().getMessageAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__NotifyAction__Group__1__Impl"


    // $ANTLR start "rule__Simulation__Group__0"
    // InternalClassroomDsl.g:3355:1: rule__Simulation__Group__0 : rule__Simulation__Group__0__Impl rule__Simulation__Group__1 ;
    public final void rule__Simulation__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3359:1: ( rule__Simulation__Group__0__Impl rule__Simulation__Group__1 )
            // InternalClassroomDsl.g:3360:2: rule__Simulation__Group__0__Impl rule__Simulation__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Simulation__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Simulation__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__0"


    // $ANTLR start "rule__Simulation__Group__0__Impl"
    // InternalClassroomDsl.g:3367:1: rule__Simulation__Group__0__Impl : ( 'simulation' ) ;
    public final void rule__Simulation__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3371:1: ( ( 'simulation' ) )
            // InternalClassroomDsl.g:3372:1: ( 'simulation' )
            {
            // InternalClassroomDsl.g:3372:1: ( 'simulation' )
            // InternalClassroomDsl.g:3373:2: 'simulation'
            {
             before(grammarAccess.getSimulationAccess().getSimulationKeyword_0()); 
            match(input,62,FOLLOW_2); 
             after(grammarAccess.getSimulationAccess().getSimulationKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__0__Impl"


    // $ANTLR start "rule__Simulation__Group__1"
    // InternalClassroomDsl.g:3382:1: rule__Simulation__Group__1 : rule__Simulation__Group__1__Impl rule__Simulation__Group__2 ;
    public final void rule__Simulation__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3386:1: ( rule__Simulation__Group__1__Impl rule__Simulation__Group__2 )
            // InternalClassroomDsl.g:3387:2: rule__Simulation__Group__1__Impl rule__Simulation__Group__2
            {
            pushFollow(FOLLOW_38);
            rule__Simulation__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Simulation__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__1"


    // $ANTLR start "rule__Simulation__Group__1__Impl"
    // InternalClassroomDsl.g:3394:1: rule__Simulation__Group__1__Impl : ( ( rule__Simulation__NameAssignment_1 ) ) ;
    public final void rule__Simulation__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3398:1: ( ( ( rule__Simulation__NameAssignment_1 ) ) )
            // InternalClassroomDsl.g:3399:1: ( ( rule__Simulation__NameAssignment_1 ) )
            {
            // InternalClassroomDsl.g:3399:1: ( ( rule__Simulation__NameAssignment_1 ) )
            // InternalClassroomDsl.g:3400:2: ( rule__Simulation__NameAssignment_1 )
            {
             before(grammarAccess.getSimulationAccess().getNameAssignment_1()); 
            // InternalClassroomDsl.g:3401:2: ( rule__Simulation__NameAssignment_1 )
            // InternalClassroomDsl.g:3401:3: rule__Simulation__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Simulation__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSimulationAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__1__Impl"


    // $ANTLR start "rule__Simulation__Group__2"
    // InternalClassroomDsl.g:3409:1: rule__Simulation__Group__2 : rule__Simulation__Group__2__Impl rule__Simulation__Group__3 ;
    public final void rule__Simulation__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3413:1: ( rule__Simulation__Group__2__Impl rule__Simulation__Group__3 )
            // InternalClassroomDsl.g:3414:2: rule__Simulation__Group__2__Impl rule__Simulation__Group__3
            {
            pushFollow(FOLLOW_7);
            rule__Simulation__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Simulation__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__2"


    // $ANTLR start "rule__Simulation__Group__2__Impl"
    // InternalClassroomDsl.g:3421:1: rule__Simulation__Group__2__Impl : ( 'classroom' ) ;
    public final void rule__Simulation__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3425:1: ( ( 'classroom' ) )
            // InternalClassroomDsl.g:3426:1: ( 'classroom' )
            {
            // InternalClassroomDsl.g:3426:1: ( 'classroom' )
            // InternalClassroomDsl.g:3427:2: 'classroom'
            {
             before(grammarAccess.getSimulationAccess().getClassroomKeyword_2()); 
            match(input,36,FOLLOW_2); 
             after(grammarAccess.getSimulationAccess().getClassroomKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__2__Impl"


    // $ANTLR start "rule__Simulation__Group__3"
    // InternalClassroomDsl.g:3436:1: rule__Simulation__Group__3 : rule__Simulation__Group__3__Impl rule__Simulation__Group__4 ;
    public final void rule__Simulation__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3440:1: ( rule__Simulation__Group__3__Impl rule__Simulation__Group__4 )
            // InternalClassroomDsl.g:3441:2: rule__Simulation__Group__3__Impl rule__Simulation__Group__4
            {
            pushFollow(FOLLOW_39);
            rule__Simulation__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Simulation__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__3"


    // $ANTLR start "rule__Simulation__Group__3__Impl"
    // InternalClassroomDsl.g:3448:1: rule__Simulation__Group__3__Impl : ( ( rule__Simulation__ClassroomAssignment_3 ) ) ;
    public final void rule__Simulation__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3452:1: ( ( ( rule__Simulation__ClassroomAssignment_3 ) ) )
            // InternalClassroomDsl.g:3453:1: ( ( rule__Simulation__ClassroomAssignment_3 ) )
            {
            // InternalClassroomDsl.g:3453:1: ( ( rule__Simulation__ClassroomAssignment_3 ) )
            // InternalClassroomDsl.g:3454:2: ( rule__Simulation__ClassroomAssignment_3 )
            {
             before(grammarAccess.getSimulationAccess().getClassroomAssignment_3()); 
            // InternalClassroomDsl.g:3455:2: ( rule__Simulation__ClassroomAssignment_3 )
            // InternalClassroomDsl.g:3455:3: rule__Simulation__ClassroomAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Simulation__ClassroomAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getSimulationAccess().getClassroomAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__3__Impl"


    // $ANTLR start "rule__Simulation__Group__4"
    // InternalClassroomDsl.g:3463:1: rule__Simulation__Group__4 : rule__Simulation__Group__4__Impl rule__Simulation__Group__5 ;
    public final void rule__Simulation__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3467:1: ( rule__Simulation__Group__4__Impl rule__Simulation__Group__5 )
            // InternalClassroomDsl.g:3468:2: rule__Simulation__Group__4__Impl rule__Simulation__Group__5
            {
            pushFollow(FOLLOW_9);
            rule__Simulation__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Simulation__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__4"


    // $ANTLR start "rule__Simulation__Group__4__Impl"
    // InternalClassroomDsl.g:3475:1: rule__Simulation__Group__4__Impl : ( 'start' ) ;
    public final void rule__Simulation__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3479:1: ( ( 'start' ) )
            // InternalClassroomDsl.g:3480:1: ( 'start' )
            {
            // InternalClassroomDsl.g:3480:1: ( 'start' )
            // InternalClassroomDsl.g:3481:2: 'start'
            {
             before(grammarAccess.getSimulationAccess().getStartKeyword_4()); 
            match(input,63,FOLLOW_2); 
             after(grammarAccess.getSimulationAccess().getStartKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__4__Impl"


    // $ANTLR start "rule__Simulation__Group__5"
    // InternalClassroomDsl.g:3490:1: rule__Simulation__Group__5 : rule__Simulation__Group__5__Impl rule__Simulation__Group__6 ;
    public final void rule__Simulation__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3494:1: ( rule__Simulation__Group__5__Impl rule__Simulation__Group__6 )
            // InternalClassroomDsl.g:3495:2: rule__Simulation__Group__5__Impl rule__Simulation__Group__6
            {
            pushFollow(FOLLOW_40);
            rule__Simulation__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Simulation__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__5"


    // $ANTLR start "rule__Simulation__Group__5__Impl"
    // InternalClassroomDsl.g:3502:1: rule__Simulation__Group__5__Impl : ( ( rule__Simulation__StartMinuteAssignment_5 ) ) ;
    public final void rule__Simulation__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3506:1: ( ( ( rule__Simulation__StartMinuteAssignment_5 ) ) )
            // InternalClassroomDsl.g:3507:1: ( ( rule__Simulation__StartMinuteAssignment_5 ) )
            {
            // InternalClassroomDsl.g:3507:1: ( ( rule__Simulation__StartMinuteAssignment_5 ) )
            // InternalClassroomDsl.g:3508:2: ( rule__Simulation__StartMinuteAssignment_5 )
            {
             before(grammarAccess.getSimulationAccess().getStartMinuteAssignment_5()); 
            // InternalClassroomDsl.g:3509:2: ( rule__Simulation__StartMinuteAssignment_5 )
            // InternalClassroomDsl.g:3509:3: rule__Simulation__StartMinuteAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Simulation__StartMinuteAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getSimulationAccess().getStartMinuteAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__5__Impl"


    // $ANTLR start "rule__Simulation__Group__6"
    // InternalClassroomDsl.g:3517:1: rule__Simulation__Group__6 : rule__Simulation__Group__6__Impl rule__Simulation__Group__7 ;
    public final void rule__Simulation__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3521:1: ( rule__Simulation__Group__6__Impl rule__Simulation__Group__7 )
            // InternalClassroomDsl.g:3522:2: rule__Simulation__Group__6__Impl rule__Simulation__Group__7
            {
            pushFollow(FOLLOW_9);
            rule__Simulation__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Simulation__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__6"


    // $ANTLR start "rule__Simulation__Group__6__Impl"
    // InternalClassroomDsl.g:3529:1: rule__Simulation__Group__6__Impl : ( 'duration' ) ;
    public final void rule__Simulation__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3533:1: ( ( 'duration' ) )
            // InternalClassroomDsl.g:3534:1: ( 'duration' )
            {
            // InternalClassroomDsl.g:3534:1: ( 'duration' )
            // InternalClassroomDsl.g:3535:2: 'duration'
            {
             before(grammarAccess.getSimulationAccess().getDurationKeyword_6()); 
            match(input,64,FOLLOW_2); 
             after(grammarAccess.getSimulationAccess().getDurationKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__6__Impl"


    // $ANTLR start "rule__Simulation__Group__7"
    // InternalClassroomDsl.g:3544:1: rule__Simulation__Group__7 : rule__Simulation__Group__7__Impl rule__Simulation__Group__8 ;
    public final void rule__Simulation__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3548:1: ( rule__Simulation__Group__7__Impl rule__Simulation__Group__8 )
            // InternalClassroomDsl.g:3549:2: rule__Simulation__Group__7__Impl rule__Simulation__Group__8
            {
            pushFollow(FOLLOW_41);
            rule__Simulation__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Simulation__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__7"


    // $ANTLR start "rule__Simulation__Group__7__Impl"
    // InternalClassroomDsl.g:3556:1: rule__Simulation__Group__7__Impl : ( ( rule__Simulation__DurationMinutesAssignment_7 ) ) ;
    public final void rule__Simulation__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3560:1: ( ( ( rule__Simulation__DurationMinutesAssignment_7 ) ) )
            // InternalClassroomDsl.g:3561:1: ( ( rule__Simulation__DurationMinutesAssignment_7 ) )
            {
            // InternalClassroomDsl.g:3561:1: ( ( rule__Simulation__DurationMinutesAssignment_7 ) )
            // InternalClassroomDsl.g:3562:2: ( rule__Simulation__DurationMinutesAssignment_7 )
            {
             before(grammarAccess.getSimulationAccess().getDurationMinutesAssignment_7()); 
            // InternalClassroomDsl.g:3563:2: ( rule__Simulation__DurationMinutesAssignment_7 )
            // InternalClassroomDsl.g:3563:3: rule__Simulation__DurationMinutesAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__Simulation__DurationMinutesAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getSimulationAccess().getDurationMinutesAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__7__Impl"


    // $ANTLR start "rule__Simulation__Group__8"
    // InternalClassroomDsl.g:3571:1: rule__Simulation__Group__8 : rule__Simulation__Group__8__Impl ;
    public final void rule__Simulation__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3575:1: ( rule__Simulation__Group__8__Impl )
            // InternalClassroomDsl.g:3576:2: rule__Simulation__Group__8__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Simulation__Group__8__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__8"


    // $ANTLR start "rule__Simulation__Group__8__Impl"
    // InternalClassroomDsl.g:3582:1: rule__Simulation__Group__8__Impl : ( ( rule__Simulation__Group_8__0 )? ) ;
    public final void rule__Simulation__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3586:1: ( ( ( rule__Simulation__Group_8__0 )? ) )
            // InternalClassroomDsl.g:3587:1: ( ( rule__Simulation__Group_8__0 )? )
            {
            // InternalClassroomDsl.g:3587:1: ( ( rule__Simulation__Group_8__0 )? )
            // InternalClassroomDsl.g:3588:2: ( rule__Simulation__Group_8__0 )?
            {
             before(grammarAccess.getSimulationAccess().getGroup_8()); 
            // InternalClassroomDsl.g:3589:2: ( rule__Simulation__Group_8__0 )?
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==65) ) {
                alt25=1;
            }
            switch (alt25) {
                case 1 :
                    // InternalClassroomDsl.g:3589:3: rule__Simulation__Group_8__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Simulation__Group_8__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getSimulationAccess().getGroup_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group__8__Impl"


    // $ANTLR start "rule__Simulation__Group_8__0"
    // InternalClassroomDsl.g:3598:1: rule__Simulation__Group_8__0 : rule__Simulation__Group_8__0__Impl rule__Simulation__Group_8__1 ;
    public final void rule__Simulation__Group_8__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3602:1: ( rule__Simulation__Group_8__0__Impl rule__Simulation__Group_8__1 )
            // InternalClassroomDsl.g:3603:2: rule__Simulation__Group_8__0__Impl rule__Simulation__Group_8__1
            {
            pushFollow(FOLLOW_9);
            rule__Simulation__Group_8__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Simulation__Group_8__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group_8__0"


    // $ANTLR start "rule__Simulation__Group_8__0__Impl"
    // InternalClassroomDsl.g:3610:1: rule__Simulation__Group_8__0__Impl : ( 'step' ) ;
    public final void rule__Simulation__Group_8__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3614:1: ( ( 'step' ) )
            // InternalClassroomDsl.g:3615:1: ( 'step' )
            {
            // InternalClassroomDsl.g:3615:1: ( 'step' )
            // InternalClassroomDsl.g:3616:2: 'step'
            {
             before(grammarAccess.getSimulationAccess().getStepKeyword_8_0()); 
            match(input,65,FOLLOW_2); 
             after(grammarAccess.getSimulationAccess().getStepKeyword_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group_8__0__Impl"


    // $ANTLR start "rule__Simulation__Group_8__1"
    // InternalClassroomDsl.g:3625:1: rule__Simulation__Group_8__1 : rule__Simulation__Group_8__1__Impl ;
    public final void rule__Simulation__Group_8__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3629:1: ( rule__Simulation__Group_8__1__Impl )
            // InternalClassroomDsl.g:3630:2: rule__Simulation__Group_8__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Simulation__Group_8__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group_8__1"


    // $ANTLR start "rule__Simulation__Group_8__1__Impl"
    // InternalClassroomDsl.g:3636:1: rule__Simulation__Group_8__1__Impl : ( ( rule__Simulation__StepMinutesAssignment_8_1 ) ) ;
    public final void rule__Simulation__Group_8__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3640:1: ( ( ( rule__Simulation__StepMinutesAssignment_8_1 ) ) )
            // InternalClassroomDsl.g:3641:1: ( ( rule__Simulation__StepMinutesAssignment_8_1 ) )
            {
            // InternalClassroomDsl.g:3641:1: ( ( rule__Simulation__StepMinutesAssignment_8_1 ) )
            // InternalClassroomDsl.g:3642:2: ( rule__Simulation__StepMinutesAssignment_8_1 )
            {
             before(grammarAccess.getSimulationAccess().getStepMinutesAssignment_8_1()); 
            // InternalClassroomDsl.g:3643:2: ( rule__Simulation__StepMinutesAssignment_8_1 )
            // InternalClassroomDsl.g:3643:3: rule__Simulation__StepMinutesAssignment_8_1
            {
            pushFollow(FOLLOW_2);
            rule__Simulation__StepMinutesAssignment_8_1();

            state._fsp--;


            }

             after(grammarAccess.getSimulationAccess().getStepMinutesAssignment_8_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__Group_8__1__Impl"


    // $ANTLR start "rule__CodeId__Group__0"
    // InternalClassroomDsl.g:3652:1: rule__CodeId__Group__0 : rule__CodeId__Group__0__Impl rule__CodeId__Group__1 ;
    public final void rule__CodeId__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3656:1: ( rule__CodeId__Group__0__Impl rule__CodeId__Group__1 )
            // InternalClassroomDsl.g:3657:2: rule__CodeId__Group__0__Impl rule__CodeId__Group__1
            {
            pushFollow(FOLLOW_42);
            rule__CodeId__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CodeId__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CodeId__Group__0"


    // $ANTLR start "rule__CodeId__Group__0__Impl"
    // InternalClassroomDsl.g:3664:1: rule__CodeId__Group__0__Impl : ( RULE_ID ) ;
    public final void rule__CodeId__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3668:1: ( ( RULE_ID ) )
            // InternalClassroomDsl.g:3669:1: ( RULE_ID )
            {
            // InternalClassroomDsl.g:3669:1: ( RULE_ID )
            // InternalClassroomDsl.g:3670:2: RULE_ID
            {
             before(grammarAccess.getCodeIdAccess().getIDTerminalRuleCall_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCodeIdAccess().getIDTerminalRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CodeId__Group__0__Impl"


    // $ANTLR start "rule__CodeId__Group__1"
    // InternalClassroomDsl.g:3679:1: rule__CodeId__Group__1 : rule__CodeId__Group__1__Impl ;
    public final void rule__CodeId__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3683:1: ( rule__CodeId__Group__1__Impl )
            // InternalClassroomDsl.g:3684:2: rule__CodeId__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CodeId__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CodeId__Group__1"


    // $ANTLR start "rule__CodeId__Group__1__Impl"
    // InternalClassroomDsl.g:3690:1: rule__CodeId__Group__1__Impl : ( ( rule__CodeId__Group_1__0 )* ) ;
    public final void rule__CodeId__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3694:1: ( ( ( rule__CodeId__Group_1__0 )* ) )
            // InternalClassroomDsl.g:3695:1: ( ( rule__CodeId__Group_1__0 )* )
            {
            // InternalClassroomDsl.g:3695:1: ( ( rule__CodeId__Group_1__0 )* )
            // InternalClassroomDsl.g:3696:2: ( rule__CodeId__Group_1__0 )*
            {
             before(grammarAccess.getCodeIdAccess().getGroup_1()); 
            // InternalClassroomDsl.g:3697:2: ( rule__CodeId__Group_1__0 )*
            loop26:
            do {
                int alt26=2;
                int LA26_0 = input.LA(1);

                if ( (LA26_0==66) ) {
                    alt26=1;
                }


                switch (alt26) {
            	case 1 :
            	    // InternalClassroomDsl.g:3697:3: rule__CodeId__Group_1__0
            	    {
            	    pushFollow(FOLLOW_43);
            	    rule__CodeId__Group_1__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop26;
                }
            } while (true);

             after(grammarAccess.getCodeIdAccess().getGroup_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CodeId__Group__1__Impl"


    // $ANTLR start "rule__CodeId__Group_1__0"
    // InternalClassroomDsl.g:3706:1: rule__CodeId__Group_1__0 : rule__CodeId__Group_1__0__Impl rule__CodeId__Group_1__1 ;
    public final void rule__CodeId__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3710:1: ( rule__CodeId__Group_1__0__Impl rule__CodeId__Group_1__1 )
            // InternalClassroomDsl.g:3711:2: rule__CodeId__Group_1__0__Impl rule__CodeId__Group_1__1
            {
            pushFollow(FOLLOW_44);
            rule__CodeId__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CodeId__Group_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CodeId__Group_1__0"


    // $ANTLR start "rule__CodeId__Group_1__0__Impl"
    // InternalClassroomDsl.g:3718:1: rule__CodeId__Group_1__0__Impl : ( '-' ) ;
    public final void rule__CodeId__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3722:1: ( ( '-' ) )
            // InternalClassroomDsl.g:3723:1: ( '-' )
            {
            // InternalClassroomDsl.g:3723:1: ( '-' )
            // InternalClassroomDsl.g:3724:2: '-'
            {
             before(grammarAccess.getCodeIdAccess().getHyphenMinusKeyword_1_0()); 
            match(input,66,FOLLOW_2); 
             after(grammarAccess.getCodeIdAccess().getHyphenMinusKeyword_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CodeId__Group_1__0__Impl"


    // $ANTLR start "rule__CodeId__Group_1__1"
    // InternalClassroomDsl.g:3733:1: rule__CodeId__Group_1__1 : rule__CodeId__Group_1__1__Impl ;
    public final void rule__CodeId__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3737:1: ( rule__CodeId__Group_1__1__Impl )
            // InternalClassroomDsl.g:3738:2: rule__CodeId__Group_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CodeId__Group_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CodeId__Group_1__1"


    // $ANTLR start "rule__CodeId__Group_1__1__Impl"
    // InternalClassroomDsl.g:3744:1: rule__CodeId__Group_1__1__Impl : ( ( rule__CodeId__Alternatives_1_1 ) ) ;
    public final void rule__CodeId__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3748:1: ( ( ( rule__CodeId__Alternatives_1_1 ) ) )
            // InternalClassroomDsl.g:3749:1: ( ( rule__CodeId__Alternatives_1_1 ) )
            {
            // InternalClassroomDsl.g:3749:1: ( ( rule__CodeId__Alternatives_1_1 ) )
            // InternalClassroomDsl.g:3750:2: ( rule__CodeId__Alternatives_1_1 )
            {
             before(grammarAccess.getCodeIdAccess().getAlternatives_1_1()); 
            // InternalClassroomDsl.g:3751:2: ( rule__CodeId__Alternatives_1_1 )
            // InternalClassroomDsl.g:3751:3: rule__CodeId__Alternatives_1_1
            {
            pushFollow(FOLLOW_2);
            rule__CodeId__Alternatives_1_1();

            state._fsp--;


            }

             after(grammarAccess.getCodeIdAccess().getAlternatives_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CodeId__Group_1__1__Impl"


    // $ANTLR start "rule__QualifiedCodeId__Group__0"
    // InternalClassroomDsl.g:3760:1: rule__QualifiedCodeId__Group__0 : rule__QualifiedCodeId__Group__0__Impl rule__QualifiedCodeId__Group__1 ;
    public final void rule__QualifiedCodeId__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3764:1: ( rule__QualifiedCodeId__Group__0__Impl rule__QualifiedCodeId__Group__1 )
            // InternalClassroomDsl.g:3765:2: rule__QualifiedCodeId__Group__0__Impl rule__QualifiedCodeId__Group__1
            {
            pushFollow(FOLLOW_45);
            rule__QualifiedCodeId__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__QualifiedCodeId__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedCodeId__Group__0"


    // $ANTLR start "rule__QualifiedCodeId__Group__0__Impl"
    // InternalClassroomDsl.g:3772:1: rule__QualifiedCodeId__Group__0__Impl : ( ruleCodeId ) ;
    public final void rule__QualifiedCodeId__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3776:1: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:3777:1: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:3777:1: ( ruleCodeId )
            // InternalClassroomDsl.g:3778:2: ruleCodeId
            {
             before(grammarAccess.getQualifiedCodeIdAccess().getCodeIdParserRuleCall_0()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getQualifiedCodeIdAccess().getCodeIdParserRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedCodeId__Group__0__Impl"


    // $ANTLR start "rule__QualifiedCodeId__Group__1"
    // InternalClassroomDsl.g:3787:1: rule__QualifiedCodeId__Group__1 : rule__QualifiedCodeId__Group__1__Impl ;
    public final void rule__QualifiedCodeId__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3791:1: ( rule__QualifiedCodeId__Group__1__Impl )
            // InternalClassroomDsl.g:3792:2: rule__QualifiedCodeId__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__QualifiedCodeId__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedCodeId__Group__1"


    // $ANTLR start "rule__QualifiedCodeId__Group__1__Impl"
    // InternalClassroomDsl.g:3798:1: rule__QualifiedCodeId__Group__1__Impl : ( ( rule__QualifiedCodeId__Group_1__0 )* ) ;
    public final void rule__QualifiedCodeId__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3802:1: ( ( ( rule__QualifiedCodeId__Group_1__0 )* ) )
            // InternalClassroomDsl.g:3803:1: ( ( rule__QualifiedCodeId__Group_1__0 )* )
            {
            // InternalClassroomDsl.g:3803:1: ( ( rule__QualifiedCodeId__Group_1__0 )* )
            // InternalClassroomDsl.g:3804:2: ( rule__QualifiedCodeId__Group_1__0 )*
            {
             before(grammarAccess.getQualifiedCodeIdAccess().getGroup_1()); 
            // InternalClassroomDsl.g:3805:2: ( rule__QualifiedCodeId__Group_1__0 )*
            loop27:
            do {
                int alt27=2;
                int LA27_0 = input.LA(1);

                if ( (LA27_0==67) ) {
                    alt27=1;
                }


                switch (alt27) {
            	case 1 :
            	    // InternalClassroomDsl.g:3805:3: rule__QualifiedCodeId__Group_1__0
            	    {
            	    pushFollow(FOLLOW_46);
            	    rule__QualifiedCodeId__Group_1__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop27;
                }
            } while (true);

             after(grammarAccess.getQualifiedCodeIdAccess().getGroup_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedCodeId__Group__1__Impl"


    // $ANTLR start "rule__QualifiedCodeId__Group_1__0"
    // InternalClassroomDsl.g:3814:1: rule__QualifiedCodeId__Group_1__0 : rule__QualifiedCodeId__Group_1__0__Impl rule__QualifiedCodeId__Group_1__1 ;
    public final void rule__QualifiedCodeId__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3818:1: ( rule__QualifiedCodeId__Group_1__0__Impl rule__QualifiedCodeId__Group_1__1 )
            // InternalClassroomDsl.g:3819:2: rule__QualifiedCodeId__Group_1__0__Impl rule__QualifiedCodeId__Group_1__1
            {
            pushFollow(FOLLOW_7);
            rule__QualifiedCodeId__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__QualifiedCodeId__Group_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedCodeId__Group_1__0"


    // $ANTLR start "rule__QualifiedCodeId__Group_1__0__Impl"
    // InternalClassroomDsl.g:3826:1: rule__QualifiedCodeId__Group_1__0__Impl : ( '.' ) ;
    public final void rule__QualifiedCodeId__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3830:1: ( ( '.' ) )
            // InternalClassroomDsl.g:3831:1: ( '.' )
            {
            // InternalClassroomDsl.g:3831:1: ( '.' )
            // InternalClassroomDsl.g:3832:2: '.'
            {
             before(grammarAccess.getQualifiedCodeIdAccess().getFullStopKeyword_1_0()); 
            match(input,67,FOLLOW_2); 
             after(grammarAccess.getQualifiedCodeIdAccess().getFullStopKeyword_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedCodeId__Group_1__0__Impl"


    // $ANTLR start "rule__QualifiedCodeId__Group_1__1"
    // InternalClassroomDsl.g:3841:1: rule__QualifiedCodeId__Group_1__1 : rule__QualifiedCodeId__Group_1__1__Impl ;
    public final void rule__QualifiedCodeId__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3845:1: ( rule__QualifiedCodeId__Group_1__1__Impl )
            // InternalClassroomDsl.g:3846:2: rule__QualifiedCodeId__Group_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__QualifiedCodeId__Group_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedCodeId__Group_1__1"


    // $ANTLR start "rule__QualifiedCodeId__Group_1__1__Impl"
    // InternalClassroomDsl.g:3852:1: rule__QualifiedCodeId__Group_1__1__Impl : ( ruleCodeId ) ;
    public final void rule__QualifiedCodeId__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3856:1: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:3857:1: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:3857:1: ( ruleCodeId )
            // InternalClassroomDsl.g:3858:2: ruleCodeId
            {
             before(grammarAccess.getQualifiedCodeIdAccess().getCodeIdParserRuleCall_1_1()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getQualifiedCodeIdAccess().getCodeIdParserRuleCall_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedCodeId__Group_1__1__Impl"


    // $ANTLR start "rule__EInt__Group__0"
    // InternalClassroomDsl.g:3868:1: rule__EInt__Group__0 : rule__EInt__Group__0__Impl rule__EInt__Group__1 ;
    public final void rule__EInt__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3872:1: ( rule__EInt__Group__0__Impl rule__EInt__Group__1 )
            // InternalClassroomDsl.g:3873:2: rule__EInt__Group__0__Impl rule__EInt__Group__1
            {
            pushFollow(FOLLOW_9);
            rule__EInt__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EInt__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__0"


    // $ANTLR start "rule__EInt__Group__0__Impl"
    // InternalClassroomDsl.g:3880:1: rule__EInt__Group__0__Impl : ( ( '-' )? ) ;
    public final void rule__EInt__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3884:1: ( ( ( '-' )? ) )
            // InternalClassroomDsl.g:3885:1: ( ( '-' )? )
            {
            // InternalClassroomDsl.g:3885:1: ( ( '-' )? )
            // InternalClassroomDsl.g:3886:2: ( '-' )?
            {
             before(grammarAccess.getEIntAccess().getHyphenMinusKeyword_0()); 
            // InternalClassroomDsl.g:3887:2: ( '-' )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==66) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // InternalClassroomDsl.g:3887:3: '-'
                    {
                    match(input,66,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getEIntAccess().getHyphenMinusKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__0__Impl"


    // $ANTLR start "rule__EInt__Group__1"
    // InternalClassroomDsl.g:3895:1: rule__EInt__Group__1 : rule__EInt__Group__1__Impl ;
    public final void rule__EInt__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3899:1: ( rule__EInt__Group__1__Impl )
            // InternalClassroomDsl.g:3900:2: rule__EInt__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EInt__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__1"


    // $ANTLR start "rule__EInt__Group__1__Impl"
    // InternalClassroomDsl.g:3906:1: rule__EInt__Group__1__Impl : ( RULE_INT ) ;
    public final void rule__EInt__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3910:1: ( ( RULE_INT ) )
            // InternalClassroomDsl.g:3911:1: ( RULE_INT )
            {
            // InternalClassroomDsl.g:3911:1: ( RULE_INT )
            // InternalClassroomDsl.g:3912:2: RULE_INT
            {
             before(grammarAccess.getEIntAccess().getINTTerminalRuleCall_1()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getEIntAccess().getINTTerminalRuleCall_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__1__Impl"


    // $ANTLR start "rule__EDouble__Group__0"
    // InternalClassroomDsl.g:3922:1: rule__EDouble__Group__0 : rule__EDouble__Group__0__Impl rule__EDouble__Group__1 ;
    public final void rule__EDouble__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3926:1: ( rule__EDouble__Group__0__Impl rule__EDouble__Group__1 )
            // InternalClassroomDsl.g:3927:2: rule__EDouble__Group__0__Impl rule__EDouble__Group__1
            {
            pushFollow(FOLLOW_9);
            rule__EDouble__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EDouble__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__0"


    // $ANTLR start "rule__EDouble__Group__0__Impl"
    // InternalClassroomDsl.g:3934:1: rule__EDouble__Group__0__Impl : ( ( '-' )? ) ;
    public final void rule__EDouble__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3938:1: ( ( ( '-' )? ) )
            // InternalClassroomDsl.g:3939:1: ( ( '-' )? )
            {
            // InternalClassroomDsl.g:3939:1: ( ( '-' )? )
            // InternalClassroomDsl.g:3940:2: ( '-' )?
            {
             before(grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_0()); 
            // InternalClassroomDsl.g:3941:2: ( '-' )?
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==66) ) {
                alt29=1;
            }
            switch (alt29) {
                case 1 :
                    // InternalClassroomDsl.g:3941:3: '-'
                    {
                    match(input,66,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__0__Impl"


    // $ANTLR start "rule__EDouble__Group__1"
    // InternalClassroomDsl.g:3949:1: rule__EDouble__Group__1 : rule__EDouble__Group__1__Impl rule__EDouble__Group__2 ;
    public final void rule__EDouble__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3953:1: ( rule__EDouble__Group__1__Impl rule__EDouble__Group__2 )
            // InternalClassroomDsl.g:3954:2: rule__EDouble__Group__1__Impl rule__EDouble__Group__2
            {
            pushFollow(FOLLOW_45);
            rule__EDouble__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EDouble__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__1"


    // $ANTLR start "rule__EDouble__Group__1__Impl"
    // InternalClassroomDsl.g:3961:1: rule__EDouble__Group__1__Impl : ( RULE_INT ) ;
    public final void rule__EDouble__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3965:1: ( ( RULE_INT ) )
            // InternalClassroomDsl.g:3966:1: ( RULE_INT )
            {
            // InternalClassroomDsl.g:3966:1: ( RULE_INT )
            // InternalClassroomDsl.g:3967:2: RULE_INT
            {
             before(grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_1()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__1__Impl"


    // $ANTLR start "rule__EDouble__Group__2"
    // InternalClassroomDsl.g:3976:1: rule__EDouble__Group__2 : rule__EDouble__Group__2__Impl ;
    public final void rule__EDouble__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3980:1: ( rule__EDouble__Group__2__Impl )
            // InternalClassroomDsl.g:3981:2: rule__EDouble__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EDouble__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__2"


    // $ANTLR start "rule__EDouble__Group__2__Impl"
    // InternalClassroomDsl.g:3987:1: rule__EDouble__Group__2__Impl : ( ( rule__EDouble__Group_2__0 )? ) ;
    public final void rule__EDouble__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:3991:1: ( ( ( rule__EDouble__Group_2__0 )? ) )
            // InternalClassroomDsl.g:3992:1: ( ( rule__EDouble__Group_2__0 )? )
            {
            // InternalClassroomDsl.g:3992:1: ( ( rule__EDouble__Group_2__0 )? )
            // InternalClassroomDsl.g:3993:2: ( rule__EDouble__Group_2__0 )?
            {
             before(grammarAccess.getEDoubleAccess().getGroup_2()); 
            // InternalClassroomDsl.g:3994:2: ( rule__EDouble__Group_2__0 )?
            int alt30=2;
            int LA30_0 = input.LA(1);

            if ( (LA30_0==67) ) {
                alt30=1;
            }
            switch (alt30) {
                case 1 :
                    // InternalClassroomDsl.g:3994:3: rule__EDouble__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__EDouble__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getEDoubleAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__2__Impl"


    // $ANTLR start "rule__EDouble__Group_2__0"
    // InternalClassroomDsl.g:4003:1: rule__EDouble__Group_2__0 : rule__EDouble__Group_2__0__Impl rule__EDouble__Group_2__1 ;
    public final void rule__EDouble__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4007:1: ( rule__EDouble__Group_2__0__Impl rule__EDouble__Group_2__1 )
            // InternalClassroomDsl.g:4008:2: rule__EDouble__Group_2__0__Impl rule__EDouble__Group_2__1
            {
            pushFollow(FOLLOW_47);
            rule__EDouble__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EDouble__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group_2__0"


    // $ANTLR start "rule__EDouble__Group_2__0__Impl"
    // InternalClassroomDsl.g:4015:1: rule__EDouble__Group_2__0__Impl : ( '.' ) ;
    public final void rule__EDouble__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4019:1: ( ( '.' ) )
            // InternalClassroomDsl.g:4020:1: ( '.' )
            {
            // InternalClassroomDsl.g:4020:1: ( '.' )
            // InternalClassroomDsl.g:4021:2: '.'
            {
             before(grammarAccess.getEDoubleAccess().getFullStopKeyword_2_0()); 
            match(input,67,FOLLOW_2); 
             after(grammarAccess.getEDoubleAccess().getFullStopKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group_2__0__Impl"


    // $ANTLR start "rule__EDouble__Group_2__1"
    // InternalClassroomDsl.g:4030:1: rule__EDouble__Group_2__1 : rule__EDouble__Group_2__1__Impl ;
    public final void rule__EDouble__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4034:1: ( rule__EDouble__Group_2__1__Impl )
            // InternalClassroomDsl.g:4035:2: rule__EDouble__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EDouble__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group_2__1"


    // $ANTLR start "rule__EDouble__Group_2__1__Impl"
    // InternalClassroomDsl.g:4041:1: rule__EDouble__Group_2__1__Impl : ( RULE_INT ) ;
    public final void rule__EDouble__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4045:1: ( ( RULE_INT ) )
            // InternalClassroomDsl.g:4046:1: ( RULE_INT )
            {
            // InternalClassroomDsl.g:4046:1: ( RULE_INT )
            // InternalClassroomDsl.g:4047:2: RULE_INT
            {
             before(grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_2_1()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group_2__1__Impl"


    // $ANTLR start "rule__CampusTwin__NameAssignment_1"
    // InternalClassroomDsl.g:4057:1: rule__CampusTwin__NameAssignment_1 : ( RULE_STRING ) ;
    public final void rule__CampusTwin__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4061:1: ( ( RULE_STRING ) )
            // InternalClassroomDsl.g:4062:2: ( RULE_STRING )
            {
            // InternalClassroomDsl.g:4062:2: ( RULE_STRING )
            // InternalClassroomDsl.g:4063:3: RULE_STRING
            {
             before(grammarAccess.getCampusTwinAccess().getNameSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCampusTwinAccess().getNameSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__NameAssignment_1"


    // $ANTLR start "rule__CampusTwin__ClassroomsAssignment_3_0"
    // InternalClassroomDsl.g:4072:1: rule__CampusTwin__ClassroomsAssignment_3_0 : ( ruleClassroom ) ;
    public final void rule__CampusTwin__ClassroomsAssignment_3_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4076:1: ( ( ruleClassroom ) )
            // InternalClassroomDsl.g:4077:2: ( ruleClassroom )
            {
            // InternalClassroomDsl.g:4077:2: ( ruleClassroom )
            // InternalClassroomDsl.g:4078:3: ruleClassroom
            {
             before(grammarAccess.getCampusTwinAccess().getClassroomsClassroomParserRuleCall_3_0_0()); 
            pushFollow(FOLLOW_2);
            ruleClassroom();

            state._fsp--;

             after(grammarAccess.getCampusTwinAccess().getClassroomsClassroomParserRuleCall_3_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__ClassroomsAssignment_3_0"


    // $ANTLR start "rule__CampusTwin__CoursesAssignment_3_1"
    // InternalClassroomDsl.g:4087:1: rule__CampusTwin__CoursesAssignment_3_1 : ( ruleCourse ) ;
    public final void rule__CampusTwin__CoursesAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4091:1: ( ( ruleCourse ) )
            // InternalClassroomDsl.g:4092:2: ( ruleCourse )
            {
            // InternalClassroomDsl.g:4092:2: ( ruleCourse )
            // InternalClassroomDsl.g:4093:3: ruleCourse
            {
             before(grammarAccess.getCampusTwinAccess().getCoursesCourseParserRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCourse();

            state._fsp--;

             after(grammarAccess.getCampusTwinAccess().getCoursesCourseParserRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__CoursesAssignment_3_1"


    // $ANTLR start "rule__CampusTwin__RulesAssignment_3_2"
    // InternalClassroomDsl.g:4102:1: rule__CampusTwin__RulesAssignment_3_2 : ( ruleAutomationRule ) ;
    public final void rule__CampusTwin__RulesAssignment_3_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4106:1: ( ( ruleAutomationRule ) )
            // InternalClassroomDsl.g:4107:2: ( ruleAutomationRule )
            {
            // InternalClassroomDsl.g:4107:2: ( ruleAutomationRule )
            // InternalClassroomDsl.g:4108:3: ruleAutomationRule
            {
             before(grammarAccess.getCampusTwinAccess().getRulesAutomationRuleParserRuleCall_3_2_0()); 
            pushFollow(FOLLOW_2);
            ruleAutomationRule();

            state._fsp--;

             after(grammarAccess.getCampusTwinAccess().getRulesAutomationRuleParserRuleCall_3_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__RulesAssignment_3_2"


    // $ANTLR start "rule__CampusTwin__SimulationsAssignment_3_3"
    // InternalClassroomDsl.g:4117:1: rule__CampusTwin__SimulationsAssignment_3_3 : ( ruleSimulation ) ;
    public final void rule__CampusTwin__SimulationsAssignment_3_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4121:1: ( ( ruleSimulation ) )
            // InternalClassroomDsl.g:4122:2: ( ruleSimulation )
            {
            // InternalClassroomDsl.g:4122:2: ( ruleSimulation )
            // InternalClassroomDsl.g:4123:3: ruleSimulation
            {
             before(grammarAccess.getCampusTwinAccess().getSimulationsSimulationParserRuleCall_3_3_0()); 
            pushFollow(FOLLOW_2);
            ruleSimulation();

            state._fsp--;

             after(grammarAccess.getCampusTwinAccess().getSimulationsSimulationParserRuleCall_3_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CampusTwin__SimulationsAssignment_3_3"


    // $ANTLR start "rule__Classroom__IdAssignment_1"
    // InternalClassroomDsl.g:4132:1: rule__Classroom__IdAssignment_1 : ( ruleCodeId ) ;
    public final void rule__Classroom__IdAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4136:1: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:4137:2: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:4137:2: ( ruleCodeId )
            // InternalClassroomDsl.g:4138:3: ruleCodeId
            {
             before(grammarAccess.getClassroomAccess().getIdCodeIdParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getClassroomAccess().getIdCodeIdParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__IdAssignment_1"


    // $ANTLR start "rule__Classroom__NameAssignment_2"
    // InternalClassroomDsl.g:4147:1: rule__Classroom__NameAssignment_2 : ( RULE_STRING ) ;
    public final void rule__Classroom__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4151:1: ( ( RULE_STRING ) )
            // InternalClassroomDsl.g:4152:2: ( RULE_STRING )
            {
            // InternalClassroomDsl.g:4152:2: ( RULE_STRING )
            // InternalClassroomDsl.g:4153:3: RULE_STRING
            {
             before(grammarAccess.getClassroomAccess().getNameSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getClassroomAccess().getNameSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__NameAssignment_2"


    // $ANTLR start "rule__Classroom__CapacityAssignment_4"
    // InternalClassroomDsl.g:4162:1: rule__Classroom__CapacityAssignment_4 : ( ruleEInt ) ;
    public final void rule__Classroom__CapacityAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4166:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4167:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4167:2: ( ruleEInt )
            // InternalClassroomDsl.g:4168:3: ruleEInt
            {
             before(grammarAccess.getClassroomAccess().getCapacityEIntParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getClassroomAccess().getCapacityEIntParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__CapacityAssignment_4"


    // $ANTLR start "rule__Classroom__FloorAssignment_6"
    // InternalClassroomDsl.g:4177:1: rule__Classroom__FloorAssignment_6 : ( ruleEInt ) ;
    public final void rule__Classroom__FloorAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4181:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4182:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4182:2: ( ruleEInt )
            // InternalClassroomDsl.g:4183:3: ruleEInt
            {
             before(grammarAccess.getClassroomAccess().getFloorEIntParserRuleCall_6_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getClassroomAccess().getFloorEIntParserRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__FloorAssignment_6"


    // $ANTLR start "rule__Classroom__EquipmentAssignment_8_0"
    // InternalClassroomDsl.g:4192:1: rule__Classroom__EquipmentAssignment_8_0 : ( ruleEquipment ) ;
    public final void rule__Classroom__EquipmentAssignment_8_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4196:1: ( ( ruleEquipment ) )
            // InternalClassroomDsl.g:4197:2: ( ruleEquipment )
            {
            // InternalClassroomDsl.g:4197:2: ( ruleEquipment )
            // InternalClassroomDsl.g:4198:3: ruleEquipment
            {
             before(grammarAccess.getClassroomAccess().getEquipmentEquipmentParserRuleCall_8_0_0()); 
            pushFollow(FOLLOW_2);
            ruleEquipment();

            state._fsp--;

             after(grammarAccess.getClassroomAccess().getEquipmentEquipmentParserRuleCall_8_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__EquipmentAssignment_8_0"


    // $ANTLR start "rule__Classroom__SensorsAssignment_8_1"
    // InternalClassroomDsl.g:4207:1: rule__Classroom__SensorsAssignment_8_1 : ( ruleSensor ) ;
    public final void rule__Classroom__SensorsAssignment_8_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4211:1: ( ( ruleSensor ) )
            // InternalClassroomDsl.g:4212:2: ( ruleSensor )
            {
            // InternalClassroomDsl.g:4212:2: ( ruleSensor )
            // InternalClassroomDsl.g:4213:3: ruleSensor
            {
             before(grammarAccess.getClassroomAccess().getSensorsSensorParserRuleCall_8_1_0()); 
            pushFollow(FOLLOW_2);
            ruleSensor();

            state._fsp--;

             after(grammarAccess.getClassroomAccess().getSensorsSensorParserRuleCall_8_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Classroom__SensorsAssignment_8_1"


    // $ANTLR start "rule__Projector__IdAssignment_1"
    // InternalClassroomDsl.g:4222:1: rule__Projector__IdAssignment_1 : ( ruleCodeId ) ;
    public final void rule__Projector__IdAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4226:1: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:4227:2: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:4227:2: ( ruleCodeId )
            // InternalClassroomDsl.g:4228:3: ruleCodeId
            {
             before(grammarAccess.getProjectorAccess().getIdCodeIdParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getProjectorAccess().getIdCodeIdParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__IdAssignment_1"


    // $ANTLR start "rule__Projector__StateAssignment_2_1"
    // InternalClassroomDsl.g:4237:1: rule__Projector__StateAssignment_2_1 : ( ruleOperationalState ) ;
    public final void rule__Projector__StateAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4241:1: ( ( ruleOperationalState ) )
            // InternalClassroomDsl.g:4242:2: ( ruleOperationalState )
            {
            // InternalClassroomDsl.g:4242:2: ( ruleOperationalState )
            // InternalClassroomDsl.g:4243:3: ruleOperationalState
            {
             before(grammarAccess.getProjectorAccess().getStateOperationalStateEnumRuleCall_2_1_0()); 
            pushFollow(FOLLOW_2);
            ruleOperationalState();

            state._fsp--;

             after(grammarAccess.getProjectorAccess().getStateOperationalStateEnumRuleCall_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Projector__StateAssignment_2_1"


    // $ANTLR start "rule__Light__IdAssignment_1"
    // InternalClassroomDsl.g:4252:1: rule__Light__IdAssignment_1 : ( ruleCodeId ) ;
    public final void rule__Light__IdAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4256:1: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:4257:2: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:4257:2: ( ruleCodeId )
            // InternalClassroomDsl.g:4258:3: ruleCodeId
            {
             before(grammarAccess.getLightAccess().getIdCodeIdParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getLightAccess().getIdCodeIdParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__IdAssignment_1"


    // $ANTLR start "rule__Light__StateAssignment_2_1"
    // InternalClassroomDsl.g:4267:1: rule__Light__StateAssignment_2_1 : ( ruleOperationalState ) ;
    public final void rule__Light__StateAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4271:1: ( ( ruleOperationalState ) )
            // InternalClassroomDsl.g:4272:2: ( ruleOperationalState )
            {
            // InternalClassroomDsl.g:4272:2: ( ruleOperationalState )
            // InternalClassroomDsl.g:4273:3: ruleOperationalState
            {
             before(grammarAccess.getLightAccess().getStateOperationalStateEnumRuleCall_2_1_0()); 
            pushFollow(FOLLOW_2);
            ruleOperationalState();

            state._fsp--;

             after(grammarAccess.getLightAccess().getStateOperationalStateEnumRuleCall_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Light__StateAssignment_2_1"


    // $ANTLR start "rule__HVAC__IdAssignment_1"
    // InternalClassroomDsl.g:4282:1: rule__HVAC__IdAssignment_1 : ( ruleCodeId ) ;
    public final void rule__HVAC__IdAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4286:1: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:4287:2: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:4287:2: ( ruleCodeId )
            // InternalClassroomDsl.g:4288:3: ruleCodeId
            {
             before(grammarAccess.getHVACAccess().getIdCodeIdParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getHVACAccess().getIdCodeIdParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__IdAssignment_1"


    // $ANTLR start "rule__HVAC__StateAssignment_2_1"
    // InternalClassroomDsl.g:4297:1: rule__HVAC__StateAssignment_2_1 : ( ruleOperationalState ) ;
    public final void rule__HVAC__StateAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4301:1: ( ( ruleOperationalState ) )
            // InternalClassroomDsl.g:4302:2: ( ruleOperationalState )
            {
            // InternalClassroomDsl.g:4302:2: ( ruleOperationalState )
            // InternalClassroomDsl.g:4303:3: ruleOperationalState
            {
             before(grammarAccess.getHVACAccess().getStateOperationalStateEnumRuleCall_2_1_0()); 
            pushFollow(FOLLOW_2);
            ruleOperationalState();

            state._fsp--;

             after(grammarAccess.getHVACAccess().getStateOperationalStateEnumRuleCall_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__StateAssignment_2_1"


    // $ANTLR start "rule__HVAC__ModeAssignment_3_1"
    // InternalClassroomDsl.g:4312:1: rule__HVAC__ModeAssignment_3_1 : ( ruleHvacMode ) ;
    public final void rule__HVAC__ModeAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4316:1: ( ( ruleHvacMode ) )
            // InternalClassroomDsl.g:4317:2: ( ruleHvacMode )
            {
            // InternalClassroomDsl.g:4317:2: ( ruleHvacMode )
            // InternalClassroomDsl.g:4318:3: ruleHvacMode
            {
             before(grammarAccess.getHVACAccess().getModeHvacModeEnumRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleHvacMode();

            state._fsp--;

             after(grammarAccess.getHVACAccess().getModeHvacModeEnumRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__HVAC__ModeAssignment_3_1"


    // $ANTLR start "rule__Sensor__IdAssignment_1"
    // InternalClassroomDsl.g:4327:1: rule__Sensor__IdAssignment_1 : ( ruleCodeId ) ;
    public final void rule__Sensor__IdAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4331:1: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:4332:2: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:4332:2: ( ruleCodeId )
            // InternalClassroomDsl.g:4333:3: ruleCodeId
            {
             before(grammarAccess.getSensorAccess().getIdCodeIdParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getSensorAccess().getIdCodeIdParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__IdAssignment_1"


    // $ANTLR start "rule__Sensor__TypeAssignment_3"
    // InternalClassroomDsl.g:4342:1: rule__Sensor__TypeAssignment_3 : ( ruleSensorType ) ;
    public final void rule__Sensor__TypeAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4346:1: ( ( ruleSensorType ) )
            // InternalClassroomDsl.g:4347:2: ( ruleSensorType )
            {
            // InternalClassroomDsl.g:4347:2: ( ruleSensorType )
            // InternalClassroomDsl.g:4348:3: ruleSensorType
            {
             before(grammarAccess.getSensorAccess().getTypeSensorTypeEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleSensorType();

            state._fsp--;

             after(grammarAccess.getSensorAccess().getTypeSensorTypeEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__TypeAssignment_3"


    // $ANTLR start "rule__Sensor__IntervalMinutesAssignment_5"
    // InternalClassroomDsl.g:4357:1: rule__Sensor__IntervalMinutesAssignment_5 : ( ruleEInt ) ;
    public final void rule__Sensor__IntervalMinutesAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4361:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4362:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4362:2: ( ruleEInt )
            // InternalClassroomDsl.g:4363:3: ruleEInt
            {
             before(grammarAccess.getSensorAccess().getIntervalMinutesEIntParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getSensorAccess().getIntervalMinutesEIntParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sensor__IntervalMinutesAssignment_5"


    // $ANTLR start "rule__Course__CodeAssignment_1"
    // InternalClassroomDsl.g:4372:1: rule__Course__CodeAssignment_1 : ( ruleCodeId ) ;
    public final void rule__Course__CodeAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4376:1: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:4377:2: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:4377:2: ( ruleCodeId )
            // InternalClassroomDsl.g:4378:3: ruleCodeId
            {
             before(grammarAccess.getCourseAccess().getCodeCodeIdParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getCourseAccess().getCodeCodeIdParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__CodeAssignment_1"


    // $ANTLR start "rule__Course__NameAssignment_2"
    // InternalClassroomDsl.g:4387:1: rule__Course__NameAssignment_2 : ( RULE_STRING ) ;
    public final void rule__Course__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4391:1: ( ( RULE_STRING ) )
            // InternalClassroomDsl.g:4392:2: ( RULE_STRING )
            {
            // InternalClassroomDsl.g:4392:2: ( RULE_STRING )
            // InternalClassroomDsl.g:4393:3: RULE_STRING
            {
             before(grammarAccess.getCourseAccess().getNameSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCourseAccess().getNameSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__NameAssignment_2"


    // $ANTLR start "rule__Course__EnrolledCountAssignment_4"
    // InternalClassroomDsl.g:4402:1: rule__Course__EnrolledCountAssignment_4 : ( ruleEInt ) ;
    public final void rule__Course__EnrolledCountAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4406:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4407:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4407:2: ( ruleEInt )
            // InternalClassroomDsl.g:4408:3: ruleEInt
            {
             before(grammarAccess.getCourseAccess().getEnrolledCountEIntParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getCourseAccess().getEnrolledCountEIntParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__EnrolledCountAssignment_4"


    // $ANTLR start "rule__Course__SlotsAssignment_6"
    // InternalClassroomDsl.g:4417:1: rule__Course__SlotsAssignment_6 : ( ruleScheduleSlot ) ;
    public final void rule__Course__SlotsAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4421:1: ( ( ruleScheduleSlot ) )
            // InternalClassroomDsl.g:4422:2: ( ruleScheduleSlot )
            {
            // InternalClassroomDsl.g:4422:2: ( ruleScheduleSlot )
            // InternalClassroomDsl.g:4423:3: ruleScheduleSlot
            {
             before(grammarAccess.getCourseAccess().getSlotsScheduleSlotParserRuleCall_6_0()); 
            pushFollow(FOLLOW_2);
            ruleScheduleSlot();

            state._fsp--;

             after(grammarAccess.getCourseAccess().getSlotsScheduleSlotParserRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Course__SlotsAssignment_6"


    // $ANTLR start "rule__ScheduleSlot__DayAssignment_1"
    // InternalClassroomDsl.g:4432:1: rule__ScheduleSlot__DayAssignment_1 : ( ruleDayOfWeek ) ;
    public final void rule__ScheduleSlot__DayAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4436:1: ( ( ruleDayOfWeek ) )
            // InternalClassroomDsl.g:4437:2: ( ruleDayOfWeek )
            {
            // InternalClassroomDsl.g:4437:2: ( ruleDayOfWeek )
            // InternalClassroomDsl.g:4438:3: ruleDayOfWeek
            {
             before(grammarAccess.getScheduleSlotAccess().getDayDayOfWeekEnumRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleDayOfWeek();

            state._fsp--;

             after(grammarAccess.getScheduleSlotAccess().getDayDayOfWeekEnumRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__DayAssignment_1"


    // $ANTLR start "rule__ScheduleSlot__StartMinuteAssignment_3"
    // InternalClassroomDsl.g:4447:1: rule__ScheduleSlot__StartMinuteAssignment_3 : ( ruleEInt ) ;
    public final void rule__ScheduleSlot__StartMinuteAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4451:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4452:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4452:2: ( ruleEInt )
            // InternalClassroomDsl.g:4453:3: ruleEInt
            {
             before(grammarAccess.getScheduleSlotAccess().getStartMinuteEIntParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getScheduleSlotAccess().getStartMinuteEIntParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__StartMinuteAssignment_3"


    // $ANTLR start "rule__ScheduleSlot__EndMinuteAssignment_5"
    // InternalClassroomDsl.g:4462:1: rule__ScheduleSlot__EndMinuteAssignment_5 : ( ruleEInt ) ;
    public final void rule__ScheduleSlot__EndMinuteAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4466:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4467:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4467:2: ( ruleEInt )
            // InternalClassroomDsl.g:4468:3: ruleEInt
            {
             before(grammarAccess.getScheduleSlotAccess().getEndMinuteEIntParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getScheduleSlotAccess().getEndMinuteEIntParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__EndMinuteAssignment_5"


    // $ANTLR start "rule__ScheduleSlot__ClassroomAssignment_7"
    // InternalClassroomDsl.g:4477:1: rule__ScheduleSlot__ClassroomAssignment_7 : ( ( ruleCodeId ) ) ;
    public final void rule__ScheduleSlot__ClassroomAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4481:1: ( ( ( ruleCodeId ) ) )
            // InternalClassroomDsl.g:4482:2: ( ( ruleCodeId ) )
            {
            // InternalClassroomDsl.g:4482:2: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:4483:3: ( ruleCodeId )
            {
             before(grammarAccess.getScheduleSlotAccess().getClassroomClassroomCrossReference_7_0()); 
            // InternalClassroomDsl.g:4484:3: ( ruleCodeId )
            // InternalClassroomDsl.g:4485:4: ruleCodeId
            {
             before(grammarAccess.getScheduleSlotAccess().getClassroomClassroomCodeIdParserRuleCall_7_0_1()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getScheduleSlotAccess().getClassroomClassroomCodeIdParserRuleCall_7_0_1()); 

            }

             after(grammarAccess.getScheduleSlotAccess().getClassroomClassroomCrossReference_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ScheduleSlot__ClassroomAssignment_7"


    // $ANTLR start "rule__AutomationRule__NameAssignment_1"
    // InternalClassroomDsl.g:4496:1: rule__AutomationRule__NameAssignment_1 : ( RULE_STRING ) ;
    public final void rule__AutomationRule__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4500:1: ( ( RULE_STRING ) )
            // InternalClassroomDsl.g:4501:2: ( RULE_STRING )
            {
            // InternalClassroomDsl.g:4501:2: ( RULE_STRING )
            // InternalClassroomDsl.g:4502:3: RULE_STRING
            {
             before(grammarAccess.getAutomationRuleAccess().getNameSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getAutomationRuleAccess().getNameSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__NameAssignment_1"


    // $ANTLR start "rule__AutomationRule__ClassroomAssignment_3"
    // InternalClassroomDsl.g:4511:1: rule__AutomationRule__ClassroomAssignment_3 : ( ( ruleCodeId ) ) ;
    public final void rule__AutomationRule__ClassroomAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4515:1: ( ( ( ruleCodeId ) ) )
            // InternalClassroomDsl.g:4516:2: ( ( ruleCodeId ) )
            {
            // InternalClassroomDsl.g:4516:2: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:4517:3: ( ruleCodeId )
            {
             before(grammarAccess.getAutomationRuleAccess().getClassroomClassroomCrossReference_3_0()); 
            // InternalClassroomDsl.g:4518:3: ( ruleCodeId )
            // InternalClassroomDsl.g:4519:4: ruleCodeId
            {
             before(grammarAccess.getAutomationRuleAccess().getClassroomClassroomCodeIdParserRuleCall_3_0_1()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getAutomationRuleAccess().getClassroomClassroomCodeIdParserRuleCall_3_0_1()); 

            }

             after(grammarAccess.getAutomationRuleAccess().getClassroomClassroomCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__ClassroomAssignment_3"


    // $ANTLR start "rule__AutomationRule__ConditionsAssignment_5_1"
    // InternalClassroomDsl.g:4530:1: rule__AutomationRule__ConditionsAssignment_5_1 : ( ruleCondition ) ;
    public final void rule__AutomationRule__ConditionsAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4534:1: ( ( ruleCondition ) )
            // InternalClassroomDsl.g:4535:2: ( ruleCondition )
            {
            // InternalClassroomDsl.g:4535:2: ( ruleCondition )
            // InternalClassroomDsl.g:4536:3: ruleCondition
            {
             before(grammarAccess.getAutomationRuleAccess().getConditionsConditionParserRuleCall_5_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCondition();

            state._fsp--;

             after(grammarAccess.getAutomationRuleAccess().getConditionsConditionParserRuleCall_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__ConditionsAssignment_5_1"


    // $ANTLR start "rule__AutomationRule__ConditionsAssignment_5_2_1"
    // InternalClassroomDsl.g:4545:1: rule__AutomationRule__ConditionsAssignment_5_2_1 : ( ruleCondition ) ;
    public final void rule__AutomationRule__ConditionsAssignment_5_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4549:1: ( ( ruleCondition ) )
            // InternalClassroomDsl.g:4550:2: ( ruleCondition )
            {
            // InternalClassroomDsl.g:4550:2: ( ruleCondition )
            // InternalClassroomDsl.g:4551:3: ruleCondition
            {
             before(grammarAccess.getAutomationRuleAccess().getConditionsConditionParserRuleCall_5_2_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCondition();

            state._fsp--;

             after(grammarAccess.getAutomationRuleAccess().getConditionsConditionParserRuleCall_5_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__ConditionsAssignment_5_2_1"


    // $ANTLR start "rule__AutomationRule__ActionsAssignment_6_1"
    // InternalClassroomDsl.g:4560:1: rule__AutomationRule__ActionsAssignment_6_1 : ( ruleAction ) ;
    public final void rule__AutomationRule__ActionsAssignment_6_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4564:1: ( ( ruleAction ) )
            // InternalClassroomDsl.g:4565:2: ( ruleAction )
            {
            // InternalClassroomDsl.g:4565:2: ( ruleAction )
            // InternalClassroomDsl.g:4566:3: ruleAction
            {
             before(grammarAccess.getAutomationRuleAccess().getActionsActionParserRuleCall_6_1_0()); 
            pushFollow(FOLLOW_2);
            ruleAction();

            state._fsp--;

             after(grammarAccess.getAutomationRuleAccess().getActionsActionParserRuleCall_6_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AutomationRule__ActionsAssignment_6_1"


    // $ANTLR start "rule__Condition__MetricAssignment_0"
    // InternalClassroomDsl.g:4575:1: rule__Condition__MetricAssignment_0 : ( ruleMetricType ) ;
    public final void rule__Condition__MetricAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4579:1: ( ( ruleMetricType ) )
            // InternalClassroomDsl.g:4580:2: ( ruleMetricType )
            {
            // InternalClassroomDsl.g:4580:2: ( ruleMetricType )
            // InternalClassroomDsl.g:4581:3: ruleMetricType
            {
             before(grammarAccess.getConditionAccess().getMetricMetricTypeEnumRuleCall_0_0()); 
            pushFollow(FOLLOW_2);
            ruleMetricType();

            state._fsp--;

             after(grammarAccess.getConditionAccess().getMetricMetricTypeEnumRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__MetricAssignment_0"


    // $ANTLR start "rule__Condition__OperatorAssignment_1"
    // InternalClassroomDsl.g:4590:1: rule__Condition__OperatorAssignment_1 : ( ruleComparisonOp ) ;
    public final void rule__Condition__OperatorAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4594:1: ( ( ruleComparisonOp ) )
            // InternalClassroomDsl.g:4595:2: ( ruleComparisonOp )
            {
            // InternalClassroomDsl.g:4595:2: ( ruleComparisonOp )
            // InternalClassroomDsl.g:4596:3: ruleComparisonOp
            {
             before(grammarAccess.getConditionAccess().getOperatorComparisonOpEnumRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleComparisonOp();

            state._fsp--;

             after(grammarAccess.getConditionAccess().getOperatorComparisonOpEnumRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__OperatorAssignment_1"


    // $ANTLR start "rule__Condition__ThresholdAssignment_2"
    // InternalClassroomDsl.g:4605:1: rule__Condition__ThresholdAssignment_2 : ( ruleEDouble ) ;
    public final void rule__Condition__ThresholdAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4609:1: ( ( ruleEDouble ) )
            // InternalClassroomDsl.g:4610:2: ( ruleEDouble )
            {
            // InternalClassroomDsl.g:4610:2: ( ruleEDouble )
            // InternalClassroomDsl.g:4611:3: ruleEDouble
            {
             before(grammarAccess.getConditionAccess().getThresholdEDoubleParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleEDouble();

            state._fsp--;

             after(grammarAccess.getConditionAccess().getThresholdEDoubleParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__ThresholdAssignment_2"


    // $ANTLR start "rule__Condition__DurationMinutesAssignment_3_1"
    // InternalClassroomDsl.g:4620:1: rule__Condition__DurationMinutesAssignment_3_1 : ( ruleEInt ) ;
    public final void rule__Condition__DurationMinutesAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4624:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4625:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4625:2: ( ruleEInt )
            // InternalClassroomDsl.g:4626:3: ruleEInt
            {
             before(grammarAccess.getConditionAccess().getDurationMinutesEIntParserRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getConditionAccess().getDurationMinutesEIntParserRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Condition__DurationMinutesAssignment_3_1"


    // $ANTLR start "rule__PowerAction__CommandAssignment_1"
    // InternalClassroomDsl.g:4635:1: rule__PowerAction__CommandAssignment_1 : ( rulePowerCommand ) ;
    public final void rule__PowerAction__CommandAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4639:1: ( ( rulePowerCommand ) )
            // InternalClassroomDsl.g:4640:2: ( rulePowerCommand )
            {
            // InternalClassroomDsl.g:4640:2: ( rulePowerCommand )
            // InternalClassroomDsl.g:4641:3: rulePowerCommand
            {
             before(grammarAccess.getPowerActionAccess().getCommandPowerCommandEnumRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            rulePowerCommand();

            state._fsp--;

             after(grammarAccess.getPowerActionAccess().getCommandPowerCommandEnumRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PowerAction__CommandAssignment_1"


    // $ANTLR start "rule__PowerAction__EquipmentAssignment_2"
    // InternalClassroomDsl.g:4650:1: rule__PowerAction__EquipmentAssignment_2 : ( ( ruleQualifiedCodeId ) ) ;
    public final void rule__PowerAction__EquipmentAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4654:1: ( ( ( ruleQualifiedCodeId ) ) )
            // InternalClassroomDsl.g:4655:2: ( ( ruleQualifiedCodeId ) )
            {
            // InternalClassroomDsl.g:4655:2: ( ( ruleQualifiedCodeId ) )
            // InternalClassroomDsl.g:4656:3: ( ruleQualifiedCodeId )
            {
             before(grammarAccess.getPowerActionAccess().getEquipmentEquipmentCrossReference_2_0()); 
            // InternalClassroomDsl.g:4657:3: ( ruleQualifiedCodeId )
            // InternalClassroomDsl.g:4658:4: ruleQualifiedCodeId
            {
             before(grammarAccess.getPowerActionAccess().getEquipmentEquipmentQualifiedCodeIdParserRuleCall_2_0_1()); 
            pushFollow(FOLLOW_2);
            ruleQualifiedCodeId();

            state._fsp--;

             after(grammarAccess.getPowerActionAccess().getEquipmentEquipmentQualifiedCodeIdParserRuleCall_2_0_1()); 

            }

             after(grammarAccess.getPowerActionAccess().getEquipmentEquipmentCrossReference_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PowerAction__EquipmentAssignment_2"


    // $ANTLR start "rule__SetHvacModeAction__EquipmentAssignment_1"
    // InternalClassroomDsl.g:4669:1: rule__SetHvacModeAction__EquipmentAssignment_1 : ( ( ruleQualifiedCodeId ) ) ;
    public final void rule__SetHvacModeAction__EquipmentAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4673:1: ( ( ( ruleQualifiedCodeId ) ) )
            // InternalClassroomDsl.g:4674:2: ( ( ruleQualifiedCodeId ) )
            {
            // InternalClassroomDsl.g:4674:2: ( ( ruleQualifiedCodeId ) )
            // InternalClassroomDsl.g:4675:3: ( ruleQualifiedCodeId )
            {
             before(grammarAccess.getSetHvacModeActionAccess().getEquipmentEquipmentCrossReference_1_0()); 
            // InternalClassroomDsl.g:4676:3: ( ruleQualifiedCodeId )
            // InternalClassroomDsl.g:4677:4: ruleQualifiedCodeId
            {
             before(grammarAccess.getSetHvacModeActionAccess().getEquipmentEquipmentQualifiedCodeIdParserRuleCall_1_0_1()); 
            pushFollow(FOLLOW_2);
            ruleQualifiedCodeId();

            state._fsp--;

             after(grammarAccess.getSetHvacModeActionAccess().getEquipmentEquipmentQualifiedCodeIdParserRuleCall_1_0_1()); 

            }

             after(grammarAccess.getSetHvacModeActionAccess().getEquipmentEquipmentCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__EquipmentAssignment_1"


    // $ANTLR start "rule__SetHvacModeAction__TargetModeAssignment_3"
    // InternalClassroomDsl.g:4688:1: rule__SetHvacModeAction__TargetModeAssignment_3 : ( ruleHvacMode ) ;
    public final void rule__SetHvacModeAction__TargetModeAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4692:1: ( ( ruleHvacMode ) )
            // InternalClassroomDsl.g:4693:2: ( ruleHvacMode )
            {
            // InternalClassroomDsl.g:4693:2: ( ruleHvacMode )
            // InternalClassroomDsl.g:4694:3: ruleHvacMode
            {
             before(grammarAccess.getSetHvacModeActionAccess().getTargetModeHvacModeEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleHvacMode();

            state._fsp--;

             after(grammarAccess.getSetHvacModeActionAccess().getTargetModeHvacModeEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetHvacModeAction__TargetModeAssignment_3"


    // $ANTLR start "rule__NotifyAction__MessageAssignment_1"
    // InternalClassroomDsl.g:4703:1: rule__NotifyAction__MessageAssignment_1 : ( RULE_STRING ) ;
    public final void rule__NotifyAction__MessageAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4707:1: ( ( RULE_STRING ) )
            // InternalClassroomDsl.g:4708:2: ( RULE_STRING )
            {
            // InternalClassroomDsl.g:4708:2: ( RULE_STRING )
            // InternalClassroomDsl.g:4709:3: RULE_STRING
            {
             before(grammarAccess.getNotifyActionAccess().getMessageSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getNotifyActionAccess().getMessageSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__NotifyAction__MessageAssignment_1"


    // $ANTLR start "rule__Simulation__NameAssignment_1"
    // InternalClassroomDsl.g:4718:1: rule__Simulation__NameAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Simulation__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4722:1: ( ( RULE_STRING ) )
            // InternalClassroomDsl.g:4723:2: ( RULE_STRING )
            {
            // InternalClassroomDsl.g:4723:2: ( RULE_STRING )
            // InternalClassroomDsl.g:4724:3: RULE_STRING
            {
             before(grammarAccess.getSimulationAccess().getNameSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getSimulationAccess().getNameSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__NameAssignment_1"


    // $ANTLR start "rule__Simulation__ClassroomAssignment_3"
    // InternalClassroomDsl.g:4733:1: rule__Simulation__ClassroomAssignment_3 : ( ( ruleCodeId ) ) ;
    public final void rule__Simulation__ClassroomAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4737:1: ( ( ( ruleCodeId ) ) )
            // InternalClassroomDsl.g:4738:2: ( ( ruleCodeId ) )
            {
            // InternalClassroomDsl.g:4738:2: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:4739:3: ( ruleCodeId )
            {
             before(grammarAccess.getSimulationAccess().getClassroomClassroomCrossReference_3_0()); 
            // InternalClassroomDsl.g:4740:3: ( ruleCodeId )
            // InternalClassroomDsl.g:4741:4: ruleCodeId
            {
             before(grammarAccess.getSimulationAccess().getClassroomClassroomCodeIdParserRuleCall_3_0_1()); 
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;

             after(grammarAccess.getSimulationAccess().getClassroomClassroomCodeIdParserRuleCall_3_0_1()); 

            }

             after(grammarAccess.getSimulationAccess().getClassroomClassroomCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__ClassroomAssignment_3"


    // $ANTLR start "rule__Simulation__StartMinuteAssignment_5"
    // InternalClassroomDsl.g:4752:1: rule__Simulation__StartMinuteAssignment_5 : ( ruleEInt ) ;
    public final void rule__Simulation__StartMinuteAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4756:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4757:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4757:2: ( ruleEInt )
            // InternalClassroomDsl.g:4758:3: ruleEInt
            {
             before(grammarAccess.getSimulationAccess().getStartMinuteEIntParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getSimulationAccess().getStartMinuteEIntParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__StartMinuteAssignment_5"


    // $ANTLR start "rule__Simulation__DurationMinutesAssignment_7"
    // InternalClassroomDsl.g:4767:1: rule__Simulation__DurationMinutesAssignment_7 : ( ruleEInt ) ;
    public final void rule__Simulation__DurationMinutesAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4771:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4772:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4772:2: ( ruleEInt )
            // InternalClassroomDsl.g:4773:3: ruleEInt
            {
             before(grammarAccess.getSimulationAccess().getDurationMinutesEIntParserRuleCall_7_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getSimulationAccess().getDurationMinutesEIntParserRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__DurationMinutesAssignment_7"


    // $ANTLR start "rule__Simulation__StepMinutesAssignment_8_1"
    // InternalClassroomDsl.g:4782:1: rule__Simulation__StepMinutesAssignment_8_1 : ( ruleEInt ) ;
    public final void rule__Simulation__StepMinutesAssignment_8_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalClassroomDsl.g:4786:1: ( ( ruleEInt ) )
            // InternalClassroomDsl.g:4787:2: ( ruleEInt )
            {
            // InternalClassroomDsl.g:4787:2: ( ruleEInt )
            // InternalClassroomDsl.g:4788:3: ruleEInt
            {
             before(grammarAccess.getSimulationAccess().getStepMinutesEIntParserRuleCall_8_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getSimulationAccess().getStepMinutesEIntParserRuleCall_8_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Simulation__StepMinutesAssignment_8_1"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x4041001800000000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x4041001000000002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000000020L,0x0000000000000004L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000168800000000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000168000000002L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000001800L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000090000000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x000000000F000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000200000000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x000000000000E000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000400000000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000800000000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0002000000000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0004000800000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0004000000000002L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000000FE0000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0008000000000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0010000000000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0020000000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0080000000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0500000800000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x000000000001E000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0200000000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0200000000000002L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x3800000000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x3800000000000002L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000070000000L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000000180000000L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000080000000000L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000001000000000L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x8000000000000000L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000002L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000004L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000004L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000008L});
    public static final BitSet FOLLOW_46 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000008L});
    public static final BitSet FOLLOW_47 = new BitSet(new long[]{0x0000000000000020L});

}