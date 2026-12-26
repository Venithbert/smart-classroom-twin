package cmp453.group26.classroom.dsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import cmp453.group26.classroom.dsl.services.ClassroomDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalClassroomDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_ID", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'campus'", "'{'", "'}'", "'classroom'", "'capacity'", "'floor'", "'projector'", "'state'", "'light'", "'hvac'", "'mode'", "'sensor'", "'type'", "'interval'", "'min'", "'course'", "'enrolled'", "'slot'", "'from'", "'to'", "'in'", "'rule'", "'for'", "'when'", "'and'", "'then'", "'power'", "'set'", "'notify'", "'simulation'", "'start'", "'duration'", "'step'", "'-'", "'.'", "'ACTIVE'", "'INACTIVE'", "'OCCUPANCY'", "'TEMPERATURE'", "'ILLUMINANCE'", "'OCCUPANCY_PERCENT'", "'MONDAY'", "'TUESDAY'", "'WEDNESDAY'", "'THURSDAY'", "'FRIDAY'", "'SATURDAY'", "'SUNDAY'", "'OFF'", "'HEATING'", "'COOLING'", "'AUTOMATIC'", "'=='", "'>'", "'<'", "'TURN_ON'", "'TURN_OFF'"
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
    public static final int RULE_ID=5;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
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
    public static final int RULE_STRING=4;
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

        public InternalClassroomDslParser(TokenStream input, ClassroomDslGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "CampusTwin";
       	}

       	@Override
       	protected ClassroomDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleCampusTwin"
    // InternalClassroomDsl.g:65:1: entryRuleCampusTwin returns [EObject current=null] : iv_ruleCampusTwin= ruleCampusTwin EOF ;
    public final EObject entryRuleCampusTwin() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCampusTwin = null;


        try {
            // InternalClassroomDsl.g:65:51: (iv_ruleCampusTwin= ruleCampusTwin EOF )
            // InternalClassroomDsl.g:66:2: iv_ruleCampusTwin= ruleCampusTwin EOF
            {
             newCompositeNode(grammarAccess.getCampusTwinRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCampusTwin=ruleCampusTwin();

            state._fsp--;

             current =iv_ruleCampusTwin; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCampusTwin"


    // $ANTLR start "ruleCampusTwin"
    // InternalClassroomDsl.g:72:1: ruleCampusTwin returns [EObject current=null] : (otherlv_0= 'campus' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_classrooms_3_0= ruleClassroom ) ) | ( (lv_courses_4_0= ruleCourse ) ) | ( (lv_rules_5_0= ruleAutomationRule ) ) | ( (lv_simulations_6_0= ruleSimulation ) ) )* otherlv_7= '}' ) ;
    public final EObject ruleCampusTwin() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_7=null;
        EObject lv_classrooms_3_0 = null;

        EObject lv_courses_4_0 = null;

        EObject lv_rules_5_0 = null;

        EObject lv_simulations_6_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:78:2: ( (otherlv_0= 'campus' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_classrooms_3_0= ruleClassroom ) ) | ( (lv_courses_4_0= ruleCourse ) ) | ( (lv_rules_5_0= ruleAutomationRule ) ) | ( (lv_simulations_6_0= ruleSimulation ) ) )* otherlv_7= '}' ) )
            // InternalClassroomDsl.g:79:2: (otherlv_0= 'campus' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_classrooms_3_0= ruleClassroom ) ) | ( (lv_courses_4_0= ruleCourse ) ) | ( (lv_rules_5_0= ruleAutomationRule ) ) | ( (lv_simulations_6_0= ruleSimulation ) ) )* otherlv_7= '}' )
            {
            // InternalClassroomDsl.g:79:2: (otherlv_0= 'campus' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_classrooms_3_0= ruleClassroom ) ) | ( (lv_courses_4_0= ruleCourse ) ) | ( (lv_rules_5_0= ruleAutomationRule ) ) | ( (lv_simulations_6_0= ruleSimulation ) ) )* otherlv_7= '}' )
            // InternalClassroomDsl.g:80:3: otherlv_0= 'campus' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_classrooms_3_0= ruleClassroom ) ) | ( (lv_courses_4_0= ruleCourse ) ) | ( (lv_rules_5_0= ruleAutomationRule ) ) | ( (lv_simulations_6_0= ruleSimulation ) ) )* otherlv_7= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getCampusTwinAccess().getCampusKeyword_0());
            		
            // InternalClassroomDsl.g:84:3: ( (lv_name_1_0= RULE_STRING ) )
            // InternalClassroomDsl.g:85:4: (lv_name_1_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:85:4: (lv_name_1_0= RULE_STRING )
            // InternalClassroomDsl.g:86:5: lv_name_1_0= RULE_STRING
            {
            lv_name_1_0=(Token)match(input,RULE_STRING,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCampusTwinAccess().getNameSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCampusTwinRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getCampusTwinAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalClassroomDsl.g:106:3: ( ( (lv_classrooms_3_0= ruleClassroom ) ) | ( (lv_courses_4_0= ruleCourse ) ) | ( (lv_rules_5_0= ruleAutomationRule ) ) | ( (lv_simulations_6_0= ruleSimulation ) ) )*
            loop1:
            do {
                int alt1=5;
                switch ( input.LA(1) ) {
                case 14:
                    {
                    alt1=1;
                    }
                    break;
                case 26:
                    {
                    alt1=2;
                    }
                    break;
                case 32:
                    {
                    alt1=3;
                    }
                    break;
                case 40:
                    {
                    alt1=4;
                    }
                    break;

                }

                switch (alt1) {
            	case 1 :
            	    // InternalClassroomDsl.g:107:4: ( (lv_classrooms_3_0= ruleClassroom ) )
            	    {
            	    // InternalClassroomDsl.g:107:4: ( (lv_classrooms_3_0= ruleClassroom ) )
            	    // InternalClassroomDsl.g:108:5: (lv_classrooms_3_0= ruleClassroom )
            	    {
            	    // InternalClassroomDsl.g:108:5: (lv_classrooms_3_0= ruleClassroom )
            	    // InternalClassroomDsl.g:109:6: lv_classrooms_3_0= ruleClassroom
            	    {

            	    						newCompositeNode(grammarAccess.getCampusTwinAccess().getClassroomsClassroomParserRuleCall_3_0_0());
            	    					
            	    pushFollow(FOLLOW_5);
            	    lv_classrooms_3_0=ruleClassroom();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getCampusTwinRule());
            	    						}
            	    						add(
            	    							current,
            	    							"classrooms",
            	    							lv_classrooms_3_0,
            	    							"cmp453.group26.classroom.dsl.ClassroomDsl.Classroom");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalClassroomDsl.g:127:4: ( (lv_courses_4_0= ruleCourse ) )
            	    {
            	    // InternalClassroomDsl.g:127:4: ( (lv_courses_4_0= ruleCourse ) )
            	    // InternalClassroomDsl.g:128:5: (lv_courses_4_0= ruleCourse )
            	    {
            	    // InternalClassroomDsl.g:128:5: (lv_courses_4_0= ruleCourse )
            	    // InternalClassroomDsl.g:129:6: lv_courses_4_0= ruleCourse
            	    {

            	    						newCompositeNode(grammarAccess.getCampusTwinAccess().getCoursesCourseParserRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_5);
            	    lv_courses_4_0=ruleCourse();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getCampusTwinRule());
            	    						}
            	    						add(
            	    							current,
            	    							"courses",
            	    							lv_courses_4_0,
            	    							"cmp453.group26.classroom.dsl.ClassroomDsl.Course");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 3 :
            	    // InternalClassroomDsl.g:147:4: ( (lv_rules_5_0= ruleAutomationRule ) )
            	    {
            	    // InternalClassroomDsl.g:147:4: ( (lv_rules_5_0= ruleAutomationRule ) )
            	    // InternalClassroomDsl.g:148:5: (lv_rules_5_0= ruleAutomationRule )
            	    {
            	    // InternalClassroomDsl.g:148:5: (lv_rules_5_0= ruleAutomationRule )
            	    // InternalClassroomDsl.g:149:6: lv_rules_5_0= ruleAutomationRule
            	    {

            	    						newCompositeNode(grammarAccess.getCampusTwinAccess().getRulesAutomationRuleParserRuleCall_3_2_0());
            	    					
            	    pushFollow(FOLLOW_5);
            	    lv_rules_5_0=ruleAutomationRule();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getCampusTwinRule());
            	    						}
            	    						add(
            	    							current,
            	    							"rules",
            	    							lv_rules_5_0,
            	    							"cmp453.group26.classroom.dsl.ClassroomDsl.AutomationRule");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 4 :
            	    // InternalClassroomDsl.g:167:4: ( (lv_simulations_6_0= ruleSimulation ) )
            	    {
            	    // InternalClassroomDsl.g:167:4: ( (lv_simulations_6_0= ruleSimulation ) )
            	    // InternalClassroomDsl.g:168:5: (lv_simulations_6_0= ruleSimulation )
            	    {
            	    // InternalClassroomDsl.g:168:5: (lv_simulations_6_0= ruleSimulation )
            	    // InternalClassroomDsl.g:169:6: lv_simulations_6_0= ruleSimulation
            	    {

            	    						newCompositeNode(grammarAccess.getCampusTwinAccess().getSimulationsSimulationParserRuleCall_3_3_0());
            	    					
            	    pushFollow(FOLLOW_5);
            	    lv_simulations_6_0=ruleSimulation();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getCampusTwinRule());
            	    						}
            	    						add(
            	    							current,
            	    							"simulations",
            	    							lv_simulations_6_0,
            	    							"cmp453.group26.classroom.dsl.ClassroomDsl.Simulation");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            otherlv_7=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getCampusTwinAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCampusTwin"


    // $ANTLR start "entryRuleClassroom"
    // InternalClassroomDsl.g:195:1: entryRuleClassroom returns [EObject current=null] : iv_ruleClassroom= ruleClassroom EOF ;
    public final EObject entryRuleClassroom() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClassroom = null;


        try {
            // InternalClassroomDsl.g:195:50: (iv_ruleClassroom= ruleClassroom EOF )
            // InternalClassroomDsl.g:196:2: iv_ruleClassroom= ruleClassroom EOF
            {
             newCompositeNode(grammarAccess.getClassroomRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleClassroom=ruleClassroom();

            state._fsp--;

             current =iv_ruleClassroom; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClassroom"


    // $ANTLR start "ruleClassroom"
    // InternalClassroomDsl.g:202:1: ruleClassroom returns [EObject current=null] : (otherlv_0= 'classroom' ( (lv_id_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'capacity' ( (lv_capacity_4_0= ruleEInt ) ) otherlv_5= 'floor' ( (lv_floor_6_0= ruleEInt ) ) otherlv_7= '{' ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) )* otherlv_10= '}' ) ;
    public final EObject ruleClassroom() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_10=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        AntlrDatatypeRuleToken lv_capacity_4_0 = null;

        AntlrDatatypeRuleToken lv_floor_6_0 = null;

        EObject lv_equipment_8_0 = null;

        EObject lv_sensors_9_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:208:2: ( (otherlv_0= 'classroom' ( (lv_id_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'capacity' ( (lv_capacity_4_0= ruleEInt ) ) otherlv_5= 'floor' ( (lv_floor_6_0= ruleEInt ) ) otherlv_7= '{' ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) )* otherlv_10= '}' ) )
            // InternalClassroomDsl.g:209:2: (otherlv_0= 'classroom' ( (lv_id_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'capacity' ( (lv_capacity_4_0= ruleEInt ) ) otherlv_5= 'floor' ( (lv_floor_6_0= ruleEInt ) ) otherlv_7= '{' ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) )* otherlv_10= '}' )
            {
            // InternalClassroomDsl.g:209:2: (otherlv_0= 'classroom' ( (lv_id_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'capacity' ( (lv_capacity_4_0= ruleEInt ) ) otherlv_5= 'floor' ( (lv_floor_6_0= ruleEInt ) ) otherlv_7= '{' ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) )* otherlv_10= '}' )
            // InternalClassroomDsl.g:210:3: otherlv_0= 'classroom' ( (lv_id_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'capacity' ( (lv_capacity_4_0= ruleEInt ) ) otherlv_5= 'floor' ( (lv_floor_6_0= ruleEInt ) ) otherlv_7= '{' ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) )* otherlv_10= '}'
            {
            otherlv_0=(Token)match(input,14,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getClassroomAccess().getClassroomKeyword_0());
            		
            // InternalClassroomDsl.g:214:3: ( (lv_id_1_0= ruleCodeId ) )
            // InternalClassroomDsl.g:215:4: (lv_id_1_0= ruleCodeId )
            {
            // InternalClassroomDsl.g:215:4: (lv_id_1_0= ruleCodeId )
            // InternalClassroomDsl.g:216:5: lv_id_1_0= ruleCodeId
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getIdCodeIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_3);
            lv_id_1_0=ruleCodeId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.CodeId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:233:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalClassroomDsl.g:234:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:234:4: (lv_name_2_0= RULE_STRING )
            // InternalClassroomDsl.g:235:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_7); 

            					newLeafNode(lv_name_2_0, grammarAccess.getClassroomAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getClassroomRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,15,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getClassroomAccess().getCapacityKeyword_3());
            		
            // InternalClassroomDsl.g:255:3: ( (lv_capacity_4_0= ruleEInt ) )
            // InternalClassroomDsl.g:256:4: (lv_capacity_4_0= ruleEInt )
            {
            // InternalClassroomDsl.g:256:4: (lv_capacity_4_0= ruleEInt )
            // InternalClassroomDsl.g:257:5: lv_capacity_4_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getCapacityEIntParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_9);
            lv_capacity_4_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"capacity",
            						lv_capacity_4_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,16,FOLLOW_8); 

            			newLeafNode(otherlv_5, grammarAccess.getClassroomAccess().getFloorKeyword_5());
            		
            // InternalClassroomDsl.g:278:3: ( (lv_floor_6_0= ruleEInt ) )
            // InternalClassroomDsl.g:279:4: (lv_floor_6_0= ruleEInt )
            {
            // InternalClassroomDsl.g:279:4: (lv_floor_6_0= ruleEInt )
            // InternalClassroomDsl.g:280:5: lv_floor_6_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getFloorEIntParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_4);
            lv_floor_6_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"floor",
            						lv_floor_6_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,12,FOLLOW_10); 

            			newLeafNode(otherlv_7, grammarAccess.getClassroomAccess().getLeftCurlyBracketKeyword_7());
            		
            // InternalClassroomDsl.g:301:3: ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) )*
            loop2:
            do {
                int alt2=3;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==17||(LA2_0>=19 && LA2_0<=20)) ) {
                    alt2=1;
                }
                else if ( (LA2_0==22) ) {
                    alt2=2;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalClassroomDsl.g:302:4: ( (lv_equipment_8_0= ruleEquipment ) )
            	    {
            	    // InternalClassroomDsl.g:302:4: ( (lv_equipment_8_0= ruleEquipment ) )
            	    // InternalClassroomDsl.g:303:5: (lv_equipment_8_0= ruleEquipment )
            	    {
            	    // InternalClassroomDsl.g:303:5: (lv_equipment_8_0= ruleEquipment )
            	    // InternalClassroomDsl.g:304:6: lv_equipment_8_0= ruleEquipment
            	    {

            	    						newCompositeNode(grammarAccess.getClassroomAccess().getEquipmentEquipmentParserRuleCall_8_0_0());
            	    					
            	    pushFollow(FOLLOW_10);
            	    lv_equipment_8_0=ruleEquipment();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getClassroomRule());
            	    						}
            	    						add(
            	    							current,
            	    							"equipment",
            	    							lv_equipment_8_0,
            	    							"cmp453.group26.classroom.dsl.ClassroomDsl.Equipment");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalClassroomDsl.g:322:4: ( (lv_sensors_9_0= ruleSensor ) )
            	    {
            	    // InternalClassroomDsl.g:322:4: ( (lv_sensors_9_0= ruleSensor ) )
            	    // InternalClassroomDsl.g:323:5: (lv_sensors_9_0= ruleSensor )
            	    {
            	    // InternalClassroomDsl.g:323:5: (lv_sensors_9_0= ruleSensor )
            	    // InternalClassroomDsl.g:324:6: lv_sensors_9_0= ruleSensor
            	    {

            	    						newCompositeNode(grammarAccess.getClassroomAccess().getSensorsSensorParserRuleCall_8_1_0());
            	    					
            	    pushFollow(FOLLOW_10);
            	    lv_sensors_9_0=ruleSensor();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getClassroomRule());
            	    						}
            	    						add(
            	    							current,
            	    							"sensors",
            	    							lv_sensors_9_0,
            	    							"cmp453.group26.classroom.dsl.ClassroomDsl.Sensor");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            otherlv_10=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_10, grammarAccess.getClassroomAccess().getRightCurlyBracketKeyword_9());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClassroom"


    // $ANTLR start "entryRuleEquipment"
    // InternalClassroomDsl.g:350:1: entryRuleEquipment returns [EObject current=null] : iv_ruleEquipment= ruleEquipment EOF ;
    public final EObject entryRuleEquipment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEquipment = null;


        try {
            // InternalClassroomDsl.g:350:50: (iv_ruleEquipment= ruleEquipment EOF )
            // InternalClassroomDsl.g:351:2: iv_ruleEquipment= ruleEquipment EOF
            {
             newCompositeNode(grammarAccess.getEquipmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEquipment=ruleEquipment();

            state._fsp--;

             current =iv_ruleEquipment; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEquipment"


    // $ANTLR start "ruleEquipment"
    // InternalClassroomDsl.g:357:1: ruleEquipment returns [EObject current=null] : (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_HVAC_2= ruleHVAC ) ;
    public final EObject ruleEquipment() throws RecognitionException {
        EObject current = null;

        EObject this_Projector_0 = null;

        EObject this_Light_1 = null;

        EObject this_HVAC_2 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:363:2: ( (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_HVAC_2= ruleHVAC ) )
            // InternalClassroomDsl.g:364:2: (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_HVAC_2= ruleHVAC )
            {
            // InternalClassroomDsl.g:364:2: (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_HVAC_2= ruleHVAC )
            int alt3=3;
            switch ( input.LA(1) ) {
            case 17:
                {
                alt3=1;
                }
                break;
            case 19:
                {
                alt3=2;
                }
                break;
            case 20:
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
                    // InternalClassroomDsl.g:365:3: this_Projector_0= ruleProjector
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getProjectorParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Projector_0=ruleProjector();

                    state._fsp--;


                    			current = this_Projector_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:374:3: this_Light_1= ruleLight
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getLightParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Light_1=ruleLight();

                    state._fsp--;


                    			current = this_Light_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:383:3: this_HVAC_2= ruleHVAC
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getHVACParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_HVAC_2=ruleHVAC();

                    state._fsp--;


                    			current = this_HVAC_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEquipment"


    // $ANTLR start "entryRuleProjector"
    // InternalClassroomDsl.g:395:1: entryRuleProjector returns [EObject current=null] : iv_ruleProjector= ruleProjector EOF ;
    public final EObject entryRuleProjector() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleProjector = null;


        try {
            // InternalClassroomDsl.g:395:50: (iv_ruleProjector= ruleProjector EOF )
            // InternalClassroomDsl.g:396:2: iv_ruleProjector= ruleProjector EOF
            {
             newCompositeNode(grammarAccess.getProjectorRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleProjector=ruleProjector();

            state._fsp--;

             current =iv_ruleProjector; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleProjector"


    // $ANTLR start "ruleProjector"
    // InternalClassroomDsl.g:402:1: ruleProjector returns [EObject current=null] : (otherlv_0= 'projector' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? ) ;
    public final EObject ruleProjector() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        Enumerator lv_state_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:408:2: ( (otherlv_0= 'projector' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? ) )
            // InternalClassroomDsl.g:409:2: (otherlv_0= 'projector' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? )
            {
            // InternalClassroomDsl.g:409:2: (otherlv_0= 'projector' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? )
            // InternalClassroomDsl.g:410:3: otherlv_0= 'projector' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )?
            {
            otherlv_0=(Token)match(input,17,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getProjectorAccess().getProjectorKeyword_0());
            		
            // InternalClassroomDsl.g:414:3: ( (lv_id_1_0= ruleCodeId ) )
            // InternalClassroomDsl.g:415:4: (lv_id_1_0= ruleCodeId )
            {
            // InternalClassroomDsl.g:415:4: (lv_id_1_0= ruleCodeId )
            // InternalClassroomDsl.g:416:5: lv_id_1_0= ruleCodeId
            {

            					newCompositeNode(grammarAccess.getProjectorAccess().getIdCodeIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_11);
            lv_id_1_0=ruleCodeId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getProjectorRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.CodeId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:433:3: (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==18) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalClassroomDsl.g:434:4: otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) )
                    {
                    otherlv_2=(Token)match(input,18,FOLLOW_12); 

                    				newLeafNode(otherlv_2, grammarAccess.getProjectorAccess().getStateKeyword_2_0());
                    			
                    // InternalClassroomDsl.g:438:4: ( (lv_state_3_0= ruleOperationalState ) )
                    // InternalClassroomDsl.g:439:5: (lv_state_3_0= ruleOperationalState )
                    {
                    // InternalClassroomDsl.g:439:5: (lv_state_3_0= ruleOperationalState )
                    // InternalClassroomDsl.g:440:6: lv_state_3_0= ruleOperationalState
                    {

                    						newCompositeNode(grammarAccess.getProjectorAccess().getStateOperationalStateEnumRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_state_3_0=ruleOperationalState();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getProjectorRule());
                    						}
                    						set(
                    							current,
                    							"state",
                    							lv_state_3_0,
                    							"cmp453.group26.classroom.dsl.ClassroomDsl.OperationalState");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleProjector"


    // $ANTLR start "entryRuleLight"
    // InternalClassroomDsl.g:462:1: entryRuleLight returns [EObject current=null] : iv_ruleLight= ruleLight EOF ;
    public final EObject entryRuleLight() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLight = null;


        try {
            // InternalClassroomDsl.g:462:46: (iv_ruleLight= ruleLight EOF )
            // InternalClassroomDsl.g:463:2: iv_ruleLight= ruleLight EOF
            {
             newCompositeNode(grammarAccess.getLightRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLight=ruleLight();

            state._fsp--;

             current =iv_ruleLight; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLight"


    // $ANTLR start "ruleLight"
    // InternalClassroomDsl.g:469:1: ruleLight returns [EObject current=null] : (otherlv_0= 'light' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? ) ;
    public final EObject ruleLight() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        Enumerator lv_state_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:475:2: ( (otherlv_0= 'light' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? ) )
            // InternalClassroomDsl.g:476:2: (otherlv_0= 'light' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? )
            {
            // InternalClassroomDsl.g:476:2: (otherlv_0= 'light' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? )
            // InternalClassroomDsl.g:477:3: otherlv_0= 'light' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )?
            {
            otherlv_0=(Token)match(input,19,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getLightAccess().getLightKeyword_0());
            		
            // InternalClassroomDsl.g:481:3: ( (lv_id_1_0= ruleCodeId ) )
            // InternalClassroomDsl.g:482:4: (lv_id_1_0= ruleCodeId )
            {
            // InternalClassroomDsl.g:482:4: (lv_id_1_0= ruleCodeId )
            // InternalClassroomDsl.g:483:5: lv_id_1_0= ruleCodeId
            {

            					newCompositeNode(grammarAccess.getLightAccess().getIdCodeIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_11);
            lv_id_1_0=ruleCodeId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLightRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.CodeId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:500:3: (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==18) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalClassroomDsl.g:501:4: otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) )
                    {
                    otherlv_2=(Token)match(input,18,FOLLOW_12); 

                    				newLeafNode(otherlv_2, grammarAccess.getLightAccess().getStateKeyword_2_0());
                    			
                    // InternalClassroomDsl.g:505:4: ( (lv_state_3_0= ruleOperationalState ) )
                    // InternalClassroomDsl.g:506:5: (lv_state_3_0= ruleOperationalState )
                    {
                    // InternalClassroomDsl.g:506:5: (lv_state_3_0= ruleOperationalState )
                    // InternalClassroomDsl.g:507:6: lv_state_3_0= ruleOperationalState
                    {

                    						newCompositeNode(grammarAccess.getLightAccess().getStateOperationalStateEnumRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_state_3_0=ruleOperationalState();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getLightRule());
                    						}
                    						set(
                    							current,
                    							"state",
                    							lv_state_3_0,
                    							"cmp453.group26.classroom.dsl.ClassroomDsl.OperationalState");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLight"


    // $ANTLR start "entryRuleHVAC"
    // InternalClassroomDsl.g:529:1: entryRuleHVAC returns [EObject current=null] : iv_ruleHVAC= ruleHVAC EOF ;
    public final EObject entryRuleHVAC() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHVAC = null;


        try {
            // InternalClassroomDsl.g:529:45: (iv_ruleHVAC= ruleHVAC EOF )
            // InternalClassroomDsl.g:530:2: iv_ruleHVAC= ruleHVAC EOF
            {
             newCompositeNode(grammarAccess.getHVACRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleHVAC=ruleHVAC();

            state._fsp--;

             current =iv_ruleHVAC; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleHVAC"


    // $ANTLR start "ruleHVAC"
    // InternalClassroomDsl.g:536:1: ruleHVAC returns [EObject current=null] : (otherlv_0= 'hvac' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? (otherlv_4= 'mode' ( (lv_mode_5_0= ruleHvacMode ) ) )? ) ;
    public final EObject ruleHVAC() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        Enumerator lv_state_3_0 = null;

        Enumerator lv_mode_5_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:542:2: ( (otherlv_0= 'hvac' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? (otherlv_4= 'mode' ( (lv_mode_5_0= ruleHvacMode ) ) )? ) )
            // InternalClassroomDsl.g:543:2: (otherlv_0= 'hvac' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? (otherlv_4= 'mode' ( (lv_mode_5_0= ruleHvacMode ) ) )? )
            {
            // InternalClassroomDsl.g:543:2: (otherlv_0= 'hvac' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? (otherlv_4= 'mode' ( (lv_mode_5_0= ruleHvacMode ) ) )? )
            // InternalClassroomDsl.g:544:3: otherlv_0= 'hvac' ( (lv_id_1_0= ruleCodeId ) ) (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )? (otherlv_4= 'mode' ( (lv_mode_5_0= ruleHvacMode ) ) )?
            {
            otherlv_0=(Token)match(input,20,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getHVACAccess().getHvacKeyword_0());
            		
            // InternalClassroomDsl.g:548:3: ( (lv_id_1_0= ruleCodeId ) )
            // InternalClassroomDsl.g:549:4: (lv_id_1_0= ruleCodeId )
            {
            // InternalClassroomDsl.g:549:4: (lv_id_1_0= ruleCodeId )
            // InternalClassroomDsl.g:550:5: lv_id_1_0= ruleCodeId
            {

            					newCompositeNode(grammarAccess.getHVACAccess().getIdCodeIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_13);
            lv_id_1_0=ruleCodeId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.CodeId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:567:3: (otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==18) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalClassroomDsl.g:568:4: otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) )
                    {
                    otherlv_2=(Token)match(input,18,FOLLOW_12); 

                    				newLeafNode(otherlv_2, grammarAccess.getHVACAccess().getStateKeyword_2_0());
                    			
                    // InternalClassroomDsl.g:572:4: ( (lv_state_3_0= ruleOperationalState ) )
                    // InternalClassroomDsl.g:573:5: (lv_state_3_0= ruleOperationalState )
                    {
                    // InternalClassroomDsl.g:573:5: (lv_state_3_0= ruleOperationalState )
                    // InternalClassroomDsl.g:574:6: lv_state_3_0= ruleOperationalState
                    {

                    						newCompositeNode(grammarAccess.getHVACAccess().getStateOperationalStateEnumRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_14);
                    lv_state_3_0=ruleOperationalState();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getHVACRule());
                    						}
                    						set(
                    							current,
                    							"state",
                    							lv_state_3_0,
                    							"cmp453.group26.classroom.dsl.ClassroomDsl.OperationalState");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalClassroomDsl.g:592:3: (otherlv_4= 'mode' ( (lv_mode_5_0= ruleHvacMode ) ) )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==21) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalClassroomDsl.g:593:4: otherlv_4= 'mode' ( (lv_mode_5_0= ruleHvacMode ) )
                    {
                    otherlv_4=(Token)match(input,21,FOLLOW_15); 

                    				newLeafNode(otherlv_4, grammarAccess.getHVACAccess().getModeKeyword_3_0());
                    			
                    // InternalClassroomDsl.g:597:4: ( (lv_mode_5_0= ruleHvacMode ) )
                    // InternalClassroomDsl.g:598:5: (lv_mode_5_0= ruleHvacMode )
                    {
                    // InternalClassroomDsl.g:598:5: (lv_mode_5_0= ruleHvacMode )
                    // InternalClassroomDsl.g:599:6: lv_mode_5_0= ruleHvacMode
                    {

                    						newCompositeNode(grammarAccess.getHVACAccess().getModeHvacModeEnumRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_mode_5_0=ruleHvacMode();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getHVACRule());
                    						}
                    						set(
                    							current,
                    							"mode",
                    							lv_mode_5_0,
                    							"cmp453.group26.classroom.dsl.ClassroomDsl.HvacMode");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleHVAC"


    // $ANTLR start "entryRuleSensor"
    // InternalClassroomDsl.g:621:1: entryRuleSensor returns [EObject current=null] : iv_ruleSensor= ruleSensor EOF ;
    public final EObject entryRuleSensor() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSensor = null;


        try {
            // InternalClassroomDsl.g:621:47: (iv_ruleSensor= ruleSensor EOF )
            // InternalClassroomDsl.g:622:2: iv_ruleSensor= ruleSensor EOF
            {
             newCompositeNode(grammarAccess.getSensorRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSensor=ruleSensor();

            state._fsp--;

             current =iv_ruleSensor; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSensor"


    // $ANTLR start "ruleSensor"
    // InternalClassroomDsl.g:628:1: ruleSensor returns [EObject current=null] : (otherlv_0= 'sensor' ( (lv_id_1_0= ruleCodeId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_intervalMinutes_5_0= ruleEInt ) ) otherlv_6= 'min' ) ;
    public final EObject ruleSensor() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        Enumerator lv_type_3_0 = null;

        AntlrDatatypeRuleToken lv_intervalMinutes_5_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:634:2: ( (otherlv_0= 'sensor' ( (lv_id_1_0= ruleCodeId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_intervalMinutes_5_0= ruleEInt ) ) otherlv_6= 'min' ) )
            // InternalClassroomDsl.g:635:2: (otherlv_0= 'sensor' ( (lv_id_1_0= ruleCodeId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_intervalMinutes_5_0= ruleEInt ) ) otherlv_6= 'min' )
            {
            // InternalClassroomDsl.g:635:2: (otherlv_0= 'sensor' ( (lv_id_1_0= ruleCodeId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_intervalMinutes_5_0= ruleEInt ) ) otherlv_6= 'min' )
            // InternalClassroomDsl.g:636:3: otherlv_0= 'sensor' ( (lv_id_1_0= ruleCodeId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_intervalMinutes_5_0= ruleEInt ) ) otherlv_6= 'min'
            {
            otherlv_0=(Token)match(input,22,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getSensorAccess().getSensorKeyword_0());
            		
            // InternalClassroomDsl.g:640:3: ( (lv_id_1_0= ruleCodeId ) )
            // InternalClassroomDsl.g:641:4: (lv_id_1_0= ruleCodeId )
            {
            // InternalClassroomDsl.g:641:4: (lv_id_1_0= ruleCodeId )
            // InternalClassroomDsl.g:642:5: lv_id_1_0= ruleCodeId
            {

            					newCompositeNode(grammarAccess.getSensorAccess().getIdCodeIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_16);
            lv_id_1_0=ruleCodeId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSensorRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.CodeId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,23,FOLLOW_17); 

            			newLeafNode(otherlv_2, grammarAccess.getSensorAccess().getTypeKeyword_2());
            		
            // InternalClassroomDsl.g:663:3: ( (lv_type_3_0= ruleSensorType ) )
            // InternalClassroomDsl.g:664:4: (lv_type_3_0= ruleSensorType )
            {
            // InternalClassroomDsl.g:664:4: (lv_type_3_0= ruleSensorType )
            // InternalClassroomDsl.g:665:5: lv_type_3_0= ruleSensorType
            {

            					newCompositeNode(grammarAccess.getSensorAccess().getTypeSensorTypeEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_18);
            lv_type_3_0=ruleSensorType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSensorRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_3_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.SensorType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,24,FOLLOW_8); 

            			newLeafNode(otherlv_4, grammarAccess.getSensorAccess().getIntervalKeyword_4());
            		
            // InternalClassroomDsl.g:686:3: ( (lv_intervalMinutes_5_0= ruleEInt ) )
            // InternalClassroomDsl.g:687:4: (lv_intervalMinutes_5_0= ruleEInt )
            {
            // InternalClassroomDsl.g:687:4: (lv_intervalMinutes_5_0= ruleEInt )
            // InternalClassroomDsl.g:688:5: lv_intervalMinutes_5_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getSensorAccess().getIntervalMinutesEIntParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_19);
            lv_intervalMinutes_5_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSensorRule());
            					}
            					set(
            						current,
            						"intervalMinutes",
            						lv_intervalMinutes_5_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,25,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getSensorAccess().getMinKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSensor"


    // $ANTLR start "entryRuleCourse"
    // InternalClassroomDsl.g:713:1: entryRuleCourse returns [EObject current=null] : iv_ruleCourse= ruleCourse EOF ;
    public final EObject entryRuleCourse() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCourse = null;


        try {
            // InternalClassroomDsl.g:713:47: (iv_ruleCourse= ruleCourse EOF )
            // InternalClassroomDsl.g:714:2: iv_ruleCourse= ruleCourse EOF
            {
             newCompositeNode(grammarAccess.getCourseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCourse=ruleCourse();

            state._fsp--;

             current =iv_ruleCourse; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCourse"


    // $ANTLR start "ruleCourse"
    // InternalClassroomDsl.g:720:1: ruleCourse returns [EObject current=null] : (otherlv_0= 'course' ( (lv_code_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'enrolled' ( (lv_enrolledCount_4_0= ruleEInt ) ) otherlv_5= '{' ( (lv_slots_6_0= ruleScheduleSlot ) )* otherlv_7= '}' ) ;
    public final EObject ruleCourse() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        AntlrDatatypeRuleToken lv_code_1_0 = null;

        AntlrDatatypeRuleToken lv_enrolledCount_4_0 = null;

        EObject lv_slots_6_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:726:2: ( (otherlv_0= 'course' ( (lv_code_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'enrolled' ( (lv_enrolledCount_4_0= ruleEInt ) ) otherlv_5= '{' ( (lv_slots_6_0= ruleScheduleSlot ) )* otherlv_7= '}' ) )
            // InternalClassroomDsl.g:727:2: (otherlv_0= 'course' ( (lv_code_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'enrolled' ( (lv_enrolledCount_4_0= ruleEInt ) ) otherlv_5= '{' ( (lv_slots_6_0= ruleScheduleSlot ) )* otherlv_7= '}' )
            {
            // InternalClassroomDsl.g:727:2: (otherlv_0= 'course' ( (lv_code_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'enrolled' ( (lv_enrolledCount_4_0= ruleEInt ) ) otherlv_5= '{' ( (lv_slots_6_0= ruleScheduleSlot ) )* otherlv_7= '}' )
            // InternalClassroomDsl.g:728:3: otherlv_0= 'course' ( (lv_code_1_0= ruleCodeId ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'enrolled' ( (lv_enrolledCount_4_0= ruleEInt ) ) otherlv_5= '{' ( (lv_slots_6_0= ruleScheduleSlot ) )* otherlv_7= '}'
            {
            otherlv_0=(Token)match(input,26,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getCourseAccess().getCourseKeyword_0());
            		
            // InternalClassroomDsl.g:732:3: ( (lv_code_1_0= ruleCodeId ) )
            // InternalClassroomDsl.g:733:4: (lv_code_1_0= ruleCodeId )
            {
            // InternalClassroomDsl.g:733:4: (lv_code_1_0= ruleCodeId )
            // InternalClassroomDsl.g:734:5: lv_code_1_0= ruleCodeId
            {

            					newCompositeNode(grammarAccess.getCourseAccess().getCodeCodeIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_3);
            lv_code_1_0=ruleCodeId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCourseRule());
            					}
            					set(
            						current,
            						"code",
            						lv_code_1_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.CodeId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:751:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalClassroomDsl.g:752:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:752:4: (lv_name_2_0= RULE_STRING )
            // InternalClassroomDsl.g:753:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_20); 

            					newLeafNode(lv_name_2_0, grammarAccess.getCourseAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCourseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,27,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getCourseAccess().getEnrolledKeyword_3());
            		
            // InternalClassroomDsl.g:773:3: ( (lv_enrolledCount_4_0= ruleEInt ) )
            // InternalClassroomDsl.g:774:4: (lv_enrolledCount_4_0= ruleEInt )
            {
            // InternalClassroomDsl.g:774:4: (lv_enrolledCount_4_0= ruleEInt )
            // InternalClassroomDsl.g:775:5: lv_enrolledCount_4_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getCourseAccess().getEnrolledCountEIntParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_4);
            lv_enrolledCount_4_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCourseRule());
            					}
            					set(
            						current,
            						"enrolledCount",
            						lv_enrolledCount_4_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,12,FOLLOW_21); 

            			newLeafNode(otherlv_5, grammarAccess.getCourseAccess().getLeftCurlyBracketKeyword_5());
            		
            // InternalClassroomDsl.g:796:3: ( (lv_slots_6_0= ruleScheduleSlot ) )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==28) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalClassroomDsl.g:797:4: (lv_slots_6_0= ruleScheduleSlot )
            	    {
            	    // InternalClassroomDsl.g:797:4: (lv_slots_6_0= ruleScheduleSlot )
            	    // InternalClassroomDsl.g:798:5: lv_slots_6_0= ruleScheduleSlot
            	    {

            	    					newCompositeNode(grammarAccess.getCourseAccess().getSlotsScheduleSlotParserRuleCall_6_0());
            	    				
            	    pushFollow(FOLLOW_21);
            	    lv_slots_6_0=ruleScheduleSlot();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getCourseRule());
            	    					}
            	    					add(
            	    						current,
            	    						"slots",
            	    						lv_slots_6_0,
            	    						"cmp453.group26.classroom.dsl.ClassroomDsl.ScheduleSlot");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

            otherlv_7=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getCourseAccess().getRightCurlyBracketKeyword_7());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCourse"


    // $ANTLR start "entryRuleScheduleSlot"
    // InternalClassroomDsl.g:823:1: entryRuleScheduleSlot returns [EObject current=null] : iv_ruleScheduleSlot= ruleScheduleSlot EOF ;
    public final EObject entryRuleScheduleSlot() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleScheduleSlot = null;


        try {
            // InternalClassroomDsl.g:823:53: (iv_ruleScheduleSlot= ruleScheduleSlot EOF )
            // InternalClassroomDsl.g:824:2: iv_ruleScheduleSlot= ruleScheduleSlot EOF
            {
             newCompositeNode(grammarAccess.getScheduleSlotRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleScheduleSlot=ruleScheduleSlot();

            state._fsp--;

             current =iv_ruleScheduleSlot; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleScheduleSlot"


    // $ANTLR start "ruleScheduleSlot"
    // InternalClassroomDsl.g:830:1: ruleScheduleSlot returns [EObject current=null] : (otherlv_0= 'slot' ( (lv_day_1_0= ruleDayOfWeek ) ) otherlv_2= 'from' ( (lv_startMinute_3_0= ruleEInt ) ) otherlv_4= 'to' ( (lv_endMinute_5_0= ruleEInt ) ) otherlv_6= 'in' ( ( ruleCodeId ) ) ) ;
    public final EObject ruleScheduleSlot() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Enumerator lv_day_1_0 = null;

        AntlrDatatypeRuleToken lv_startMinute_3_0 = null;

        AntlrDatatypeRuleToken lv_endMinute_5_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:836:2: ( (otherlv_0= 'slot' ( (lv_day_1_0= ruleDayOfWeek ) ) otherlv_2= 'from' ( (lv_startMinute_3_0= ruleEInt ) ) otherlv_4= 'to' ( (lv_endMinute_5_0= ruleEInt ) ) otherlv_6= 'in' ( ( ruleCodeId ) ) ) )
            // InternalClassroomDsl.g:837:2: (otherlv_0= 'slot' ( (lv_day_1_0= ruleDayOfWeek ) ) otherlv_2= 'from' ( (lv_startMinute_3_0= ruleEInt ) ) otherlv_4= 'to' ( (lv_endMinute_5_0= ruleEInt ) ) otherlv_6= 'in' ( ( ruleCodeId ) ) )
            {
            // InternalClassroomDsl.g:837:2: (otherlv_0= 'slot' ( (lv_day_1_0= ruleDayOfWeek ) ) otherlv_2= 'from' ( (lv_startMinute_3_0= ruleEInt ) ) otherlv_4= 'to' ( (lv_endMinute_5_0= ruleEInt ) ) otherlv_6= 'in' ( ( ruleCodeId ) ) )
            // InternalClassroomDsl.g:838:3: otherlv_0= 'slot' ( (lv_day_1_0= ruleDayOfWeek ) ) otherlv_2= 'from' ( (lv_startMinute_3_0= ruleEInt ) ) otherlv_4= 'to' ( (lv_endMinute_5_0= ruleEInt ) ) otherlv_6= 'in' ( ( ruleCodeId ) )
            {
            otherlv_0=(Token)match(input,28,FOLLOW_22); 

            			newLeafNode(otherlv_0, grammarAccess.getScheduleSlotAccess().getSlotKeyword_0());
            		
            // InternalClassroomDsl.g:842:3: ( (lv_day_1_0= ruleDayOfWeek ) )
            // InternalClassroomDsl.g:843:4: (lv_day_1_0= ruleDayOfWeek )
            {
            // InternalClassroomDsl.g:843:4: (lv_day_1_0= ruleDayOfWeek )
            // InternalClassroomDsl.g:844:5: lv_day_1_0= ruleDayOfWeek
            {

            					newCompositeNode(grammarAccess.getScheduleSlotAccess().getDayDayOfWeekEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_23);
            lv_day_1_0=ruleDayOfWeek();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScheduleSlotRule());
            					}
            					set(
            						current,
            						"day",
            						lv_day_1_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.DayOfWeek");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,29,FOLLOW_8); 

            			newLeafNode(otherlv_2, grammarAccess.getScheduleSlotAccess().getFromKeyword_2());
            		
            // InternalClassroomDsl.g:865:3: ( (lv_startMinute_3_0= ruleEInt ) )
            // InternalClassroomDsl.g:866:4: (lv_startMinute_3_0= ruleEInt )
            {
            // InternalClassroomDsl.g:866:4: (lv_startMinute_3_0= ruleEInt )
            // InternalClassroomDsl.g:867:5: lv_startMinute_3_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getScheduleSlotAccess().getStartMinuteEIntParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_24);
            lv_startMinute_3_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScheduleSlotRule());
            					}
            					set(
            						current,
            						"startMinute",
            						lv_startMinute_3_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,30,FOLLOW_8); 

            			newLeafNode(otherlv_4, grammarAccess.getScheduleSlotAccess().getToKeyword_4());
            		
            // InternalClassroomDsl.g:888:3: ( (lv_endMinute_5_0= ruleEInt ) )
            // InternalClassroomDsl.g:889:4: (lv_endMinute_5_0= ruleEInt )
            {
            // InternalClassroomDsl.g:889:4: (lv_endMinute_5_0= ruleEInt )
            // InternalClassroomDsl.g:890:5: lv_endMinute_5_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getScheduleSlotAccess().getEndMinuteEIntParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_25);
            lv_endMinute_5_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScheduleSlotRule());
            					}
            					set(
            						current,
            						"endMinute",
            						lv_endMinute_5_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,31,FOLLOW_6); 

            			newLeafNode(otherlv_6, grammarAccess.getScheduleSlotAccess().getInKeyword_6());
            		
            // InternalClassroomDsl.g:911:3: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:912:4: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:912:4: ( ruleCodeId )
            // InternalClassroomDsl.g:913:5: ruleCodeId
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getScheduleSlotRule());
            					}
            				

            					newCompositeNode(grammarAccess.getScheduleSlotAccess().getClassroomClassroomCrossReference_7_0());
            				
            pushFollow(FOLLOW_2);
            ruleCodeId();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleScheduleSlot"


    // $ANTLR start "entryRuleAutomationRule"
    // InternalClassroomDsl.g:931:1: entryRuleAutomationRule returns [EObject current=null] : iv_ruleAutomationRule= ruleAutomationRule EOF ;
    public final EObject entryRuleAutomationRule() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAutomationRule = null;


        try {
            // InternalClassroomDsl.g:931:55: (iv_ruleAutomationRule= ruleAutomationRule EOF )
            // InternalClassroomDsl.g:932:2: iv_ruleAutomationRule= ruleAutomationRule EOF
            {
             newCompositeNode(grammarAccess.getAutomationRuleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAutomationRule=ruleAutomationRule();

            state._fsp--;

             current =iv_ruleAutomationRule; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAutomationRule"


    // $ANTLR start "ruleAutomationRule"
    // InternalClassroomDsl.g:938:1: ruleAutomationRule returns [EObject current=null] : (otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'for' ( ( ruleCodeId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= 'and' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}' ) ;
    public final EObject ruleAutomationRule() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        EObject lv_conditions_6_0 = null;

        EObject lv_conditions_8_0 = null;

        EObject lv_actions_10_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:944:2: ( (otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'for' ( ( ruleCodeId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= 'and' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}' ) )
            // InternalClassroomDsl.g:945:2: (otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'for' ( ( ruleCodeId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= 'and' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}' )
            {
            // InternalClassroomDsl.g:945:2: (otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'for' ( ( ruleCodeId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= 'and' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}' )
            // InternalClassroomDsl.g:946:3: otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'for' ( ( ruleCodeId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= 'and' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,32,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getAutomationRuleAccess().getRuleKeyword_0());
            		
            // InternalClassroomDsl.g:950:3: ( (lv_name_1_0= RULE_STRING ) )
            // InternalClassroomDsl.g:951:4: (lv_name_1_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:951:4: (lv_name_1_0= RULE_STRING )
            // InternalClassroomDsl.g:952:5: lv_name_1_0= RULE_STRING
            {
            lv_name_1_0=(Token)match(input,RULE_STRING,FOLLOW_26); 

            					newLeafNode(lv_name_1_0, grammarAccess.getAutomationRuleAccess().getNameSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAutomationRuleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,33,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getAutomationRuleAccess().getForKeyword_2());
            		
            // InternalClassroomDsl.g:972:3: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:973:4: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:973:4: ( ruleCodeId )
            // InternalClassroomDsl.g:974:5: ruleCodeId
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAutomationRuleRule());
            					}
            				

            					newCompositeNode(grammarAccess.getAutomationRuleAccess().getClassroomClassroomCrossReference_3_0());
            				
            pushFollow(FOLLOW_4);
            ruleCodeId();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,12,FOLLOW_27); 

            			newLeafNode(otherlv_4, grammarAccess.getAutomationRuleAccess().getLeftCurlyBracketKeyword_4());
            		
            // InternalClassroomDsl.g:992:3: (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= 'and' ( (lv_conditions_8_0= ruleCondition ) ) )* )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==34) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalClassroomDsl.g:993:4: otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= 'and' ( (lv_conditions_8_0= ruleCondition ) ) )*
                    {
                    otherlv_5=(Token)match(input,34,FOLLOW_28); 

                    				newLeafNode(otherlv_5, grammarAccess.getAutomationRuleAccess().getWhenKeyword_5_0());
                    			
                    // InternalClassroomDsl.g:997:4: ( (lv_conditions_6_0= ruleCondition ) )
                    // InternalClassroomDsl.g:998:5: (lv_conditions_6_0= ruleCondition )
                    {
                    // InternalClassroomDsl.g:998:5: (lv_conditions_6_0= ruleCondition )
                    // InternalClassroomDsl.g:999:6: lv_conditions_6_0= ruleCondition
                    {

                    						newCompositeNode(grammarAccess.getAutomationRuleAccess().getConditionsConditionParserRuleCall_5_1_0());
                    					
                    pushFollow(FOLLOW_29);
                    lv_conditions_6_0=ruleCondition();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getAutomationRuleRule());
                    						}
                    						add(
                    							current,
                    							"conditions",
                    							lv_conditions_6_0,
                    							"cmp453.group26.classroom.dsl.ClassroomDsl.Condition");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalClassroomDsl.g:1016:4: (otherlv_7= 'and' ( (lv_conditions_8_0= ruleCondition ) ) )*
                    loop9:
                    do {
                        int alt9=2;
                        int LA9_0 = input.LA(1);

                        if ( (LA9_0==35) ) {
                            alt9=1;
                        }


                        switch (alt9) {
                    	case 1 :
                    	    // InternalClassroomDsl.g:1017:5: otherlv_7= 'and' ( (lv_conditions_8_0= ruleCondition ) )
                    	    {
                    	    otherlv_7=(Token)match(input,35,FOLLOW_28); 

                    	    					newLeafNode(otherlv_7, grammarAccess.getAutomationRuleAccess().getAndKeyword_5_2_0());
                    	    				
                    	    // InternalClassroomDsl.g:1021:5: ( (lv_conditions_8_0= ruleCondition ) )
                    	    // InternalClassroomDsl.g:1022:6: (lv_conditions_8_0= ruleCondition )
                    	    {
                    	    // InternalClassroomDsl.g:1022:6: (lv_conditions_8_0= ruleCondition )
                    	    // InternalClassroomDsl.g:1023:7: lv_conditions_8_0= ruleCondition
                    	    {

                    	    							newCompositeNode(grammarAccess.getAutomationRuleAccess().getConditionsConditionParserRuleCall_5_2_1_0());
                    	    						
                    	    pushFollow(FOLLOW_29);
                    	    lv_conditions_8_0=ruleCondition();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getAutomationRuleRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"conditions",
                    	    								lv_conditions_8_0,
                    	    								"cmp453.group26.classroom.dsl.ClassroomDsl.Condition");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop9;
                        }
                    } while (true);


                    }
                    break;

            }

            // InternalClassroomDsl.g:1042:3: (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==36) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalClassroomDsl.g:1043:4: otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )*
                    {
                    otherlv_9=(Token)match(input,36,FOLLOW_30); 

                    				newLeafNode(otherlv_9, grammarAccess.getAutomationRuleAccess().getThenKeyword_6_0());
                    			
                    // InternalClassroomDsl.g:1047:4: ( (lv_actions_10_0= ruleAction ) )*
                    loop11:
                    do {
                        int alt11=2;
                        int LA11_0 = input.LA(1);

                        if ( ((LA11_0>=37 && LA11_0<=39)) ) {
                            alt11=1;
                        }


                        switch (alt11) {
                    	case 1 :
                    	    // InternalClassroomDsl.g:1048:5: (lv_actions_10_0= ruleAction )
                    	    {
                    	    // InternalClassroomDsl.g:1048:5: (lv_actions_10_0= ruleAction )
                    	    // InternalClassroomDsl.g:1049:6: lv_actions_10_0= ruleAction
                    	    {

                    	    						newCompositeNode(grammarAccess.getAutomationRuleAccess().getActionsActionParserRuleCall_6_1_0());
                    	    					
                    	    pushFollow(FOLLOW_30);
                    	    lv_actions_10_0=ruleAction();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getAutomationRuleRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"actions",
                    	    							lv_actions_10_0,
                    	    							"cmp453.group26.classroom.dsl.ClassroomDsl.Action");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop11;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_11=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getAutomationRuleAccess().getRightCurlyBracketKeyword_7());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAutomationRule"


    // $ANTLR start "entryRuleCondition"
    // InternalClassroomDsl.g:1075:1: entryRuleCondition returns [EObject current=null] : iv_ruleCondition= ruleCondition EOF ;
    public final EObject entryRuleCondition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCondition = null;


        try {
            // InternalClassroomDsl.g:1075:50: (iv_ruleCondition= ruleCondition EOF )
            // InternalClassroomDsl.g:1076:2: iv_ruleCondition= ruleCondition EOF
            {
             newCompositeNode(grammarAccess.getConditionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCondition=ruleCondition();

            state._fsp--;

             current =iv_ruleCondition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCondition"


    // $ANTLR start "ruleCondition"
    // InternalClassroomDsl.g:1082:1: ruleCondition returns [EObject current=null] : ( ( (lv_metric_0_0= ruleMetricType ) ) ( (lv_operator_1_0= ruleComparisonOp ) ) ( (lv_threshold_2_0= ruleEDouble ) ) (otherlv_3= 'for' ( (lv_durationMinutes_4_0= ruleEInt ) ) otherlv_5= 'min' )? ) ;
    public final EObject ruleCondition() throws RecognitionException {
        EObject current = null;

        Token otherlv_3=null;
        Token otherlv_5=null;
        Enumerator lv_metric_0_0 = null;

        Enumerator lv_operator_1_0 = null;

        AntlrDatatypeRuleToken lv_threshold_2_0 = null;

        AntlrDatatypeRuleToken lv_durationMinutes_4_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1088:2: ( ( ( (lv_metric_0_0= ruleMetricType ) ) ( (lv_operator_1_0= ruleComparisonOp ) ) ( (lv_threshold_2_0= ruleEDouble ) ) (otherlv_3= 'for' ( (lv_durationMinutes_4_0= ruleEInt ) ) otherlv_5= 'min' )? ) )
            // InternalClassroomDsl.g:1089:2: ( ( (lv_metric_0_0= ruleMetricType ) ) ( (lv_operator_1_0= ruleComparisonOp ) ) ( (lv_threshold_2_0= ruleEDouble ) ) (otherlv_3= 'for' ( (lv_durationMinutes_4_0= ruleEInt ) ) otherlv_5= 'min' )? )
            {
            // InternalClassroomDsl.g:1089:2: ( ( (lv_metric_0_0= ruleMetricType ) ) ( (lv_operator_1_0= ruleComparisonOp ) ) ( (lv_threshold_2_0= ruleEDouble ) ) (otherlv_3= 'for' ( (lv_durationMinutes_4_0= ruleEInt ) ) otherlv_5= 'min' )? )
            // InternalClassroomDsl.g:1090:3: ( (lv_metric_0_0= ruleMetricType ) ) ( (lv_operator_1_0= ruleComparisonOp ) ) ( (lv_threshold_2_0= ruleEDouble ) ) (otherlv_3= 'for' ( (lv_durationMinutes_4_0= ruleEInt ) ) otherlv_5= 'min' )?
            {
            // InternalClassroomDsl.g:1090:3: ( (lv_metric_0_0= ruleMetricType ) )
            // InternalClassroomDsl.g:1091:4: (lv_metric_0_0= ruleMetricType )
            {
            // InternalClassroomDsl.g:1091:4: (lv_metric_0_0= ruleMetricType )
            // InternalClassroomDsl.g:1092:5: lv_metric_0_0= ruleMetricType
            {

            					newCompositeNode(grammarAccess.getConditionAccess().getMetricMetricTypeEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_31);
            lv_metric_0_0=ruleMetricType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getConditionRule());
            					}
            					set(
            						current,
            						"metric",
            						lv_metric_0_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.MetricType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1109:3: ( (lv_operator_1_0= ruleComparisonOp ) )
            // InternalClassroomDsl.g:1110:4: (lv_operator_1_0= ruleComparisonOp )
            {
            // InternalClassroomDsl.g:1110:4: (lv_operator_1_0= ruleComparisonOp )
            // InternalClassroomDsl.g:1111:5: lv_operator_1_0= ruleComparisonOp
            {

            					newCompositeNode(grammarAccess.getConditionAccess().getOperatorComparisonOpEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_8);
            lv_operator_1_0=ruleComparisonOp();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getConditionRule());
            					}
            					set(
            						current,
            						"operator",
            						lv_operator_1_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.ComparisonOp");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1128:3: ( (lv_threshold_2_0= ruleEDouble ) )
            // InternalClassroomDsl.g:1129:4: (lv_threshold_2_0= ruleEDouble )
            {
            // InternalClassroomDsl.g:1129:4: (lv_threshold_2_0= ruleEDouble )
            // InternalClassroomDsl.g:1130:5: lv_threshold_2_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getConditionAccess().getThresholdEDoubleParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_32);
            lv_threshold_2_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getConditionRule());
            					}
            					set(
            						current,
            						"threshold",
            						lv_threshold_2_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1147:3: (otherlv_3= 'for' ( (lv_durationMinutes_4_0= ruleEInt ) ) otherlv_5= 'min' )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==33) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalClassroomDsl.g:1148:4: otherlv_3= 'for' ( (lv_durationMinutes_4_0= ruleEInt ) ) otherlv_5= 'min'
                    {
                    otherlv_3=(Token)match(input,33,FOLLOW_8); 

                    				newLeafNode(otherlv_3, grammarAccess.getConditionAccess().getForKeyword_3_0());
                    			
                    // InternalClassroomDsl.g:1152:4: ( (lv_durationMinutes_4_0= ruleEInt ) )
                    // InternalClassroomDsl.g:1153:5: (lv_durationMinutes_4_0= ruleEInt )
                    {
                    // InternalClassroomDsl.g:1153:5: (lv_durationMinutes_4_0= ruleEInt )
                    // InternalClassroomDsl.g:1154:6: lv_durationMinutes_4_0= ruleEInt
                    {

                    						newCompositeNode(grammarAccess.getConditionAccess().getDurationMinutesEIntParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_19);
                    lv_durationMinutes_4_0=ruleEInt();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getConditionRule());
                    						}
                    						set(
                    							current,
                    							"durationMinutes",
                    							lv_durationMinutes_4_0,
                    							"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    otherlv_5=(Token)match(input,25,FOLLOW_2); 

                    				newLeafNode(otherlv_5, grammarAccess.getConditionAccess().getMinKeyword_3_2());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCondition"


    // $ANTLR start "entryRuleAction"
    // InternalClassroomDsl.g:1180:1: entryRuleAction returns [EObject current=null] : iv_ruleAction= ruleAction EOF ;
    public final EObject entryRuleAction() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAction = null;


        try {
            // InternalClassroomDsl.g:1180:47: (iv_ruleAction= ruleAction EOF )
            // InternalClassroomDsl.g:1181:2: iv_ruleAction= ruleAction EOF
            {
             newCompositeNode(grammarAccess.getActionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAction=ruleAction();

            state._fsp--;

             current =iv_ruleAction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAction"


    // $ANTLR start "ruleAction"
    // InternalClassroomDsl.g:1187:1: ruleAction returns [EObject current=null] : (this_PowerAction_0= rulePowerAction | this_SetHvacModeAction_1= ruleSetHvacModeAction | this_NotifyAction_2= ruleNotifyAction ) ;
    public final EObject ruleAction() throws RecognitionException {
        EObject current = null;

        EObject this_PowerAction_0 = null;

        EObject this_SetHvacModeAction_1 = null;

        EObject this_NotifyAction_2 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1193:2: ( (this_PowerAction_0= rulePowerAction | this_SetHvacModeAction_1= ruleSetHvacModeAction | this_NotifyAction_2= ruleNotifyAction ) )
            // InternalClassroomDsl.g:1194:2: (this_PowerAction_0= rulePowerAction | this_SetHvacModeAction_1= ruleSetHvacModeAction | this_NotifyAction_2= ruleNotifyAction )
            {
            // InternalClassroomDsl.g:1194:2: (this_PowerAction_0= rulePowerAction | this_SetHvacModeAction_1= ruleSetHvacModeAction | this_NotifyAction_2= ruleNotifyAction )
            int alt14=3;
            switch ( input.LA(1) ) {
            case 37:
                {
                alt14=1;
                }
                break;
            case 38:
                {
                alt14=2;
                }
                break;
            case 39:
                {
                alt14=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }

            switch (alt14) {
                case 1 :
                    // InternalClassroomDsl.g:1195:3: this_PowerAction_0= rulePowerAction
                    {

                    			newCompositeNode(grammarAccess.getActionAccess().getPowerActionParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_PowerAction_0=rulePowerAction();

                    state._fsp--;


                    			current = this_PowerAction_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1204:3: this_SetHvacModeAction_1= ruleSetHvacModeAction
                    {

                    			newCompositeNode(grammarAccess.getActionAccess().getSetHvacModeActionParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_SetHvacModeAction_1=ruleSetHvacModeAction();

                    state._fsp--;


                    			current = this_SetHvacModeAction_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1213:3: this_NotifyAction_2= ruleNotifyAction
                    {

                    			newCompositeNode(grammarAccess.getActionAccess().getNotifyActionParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_NotifyAction_2=ruleNotifyAction();

                    state._fsp--;


                    			current = this_NotifyAction_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAction"


    // $ANTLR start "entryRulePowerAction"
    // InternalClassroomDsl.g:1225:1: entryRulePowerAction returns [EObject current=null] : iv_rulePowerAction= rulePowerAction EOF ;
    public final EObject entryRulePowerAction() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePowerAction = null;


        try {
            // InternalClassroomDsl.g:1225:52: (iv_rulePowerAction= rulePowerAction EOF )
            // InternalClassroomDsl.g:1226:2: iv_rulePowerAction= rulePowerAction EOF
            {
             newCompositeNode(grammarAccess.getPowerActionRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePowerAction=rulePowerAction();

            state._fsp--;

             current =iv_rulePowerAction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePowerAction"


    // $ANTLR start "rulePowerAction"
    // InternalClassroomDsl.g:1232:1: rulePowerAction returns [EObject current=null] : (otherlv_0= 'power' ( (lv_command_1_0= rulePowerCommand ) ) ( ( ruleQualifiedCodeId ) ) ) ;
    public final EObject rulePowerAction() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Enumerator lv_command_1_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1238:2: ( (otherlv_0= 'power' ( (lv_command_1_0= rulePowerCommand ) ) ( ( ruleQualifiedCodeId ) ) ) )
            // InternalClassroomDsl.g:1239:2: (otherlv_0= 'power' ( (lv_command_1_0= rulePowerCommand ) ) ( ( ruleQualifiedCodeId ) ) )
            {
            // InternalClassroomDsl.g:1239:2: (otherlv_0= 'power' ( (lv_command_1_0= rulePowerCommand ) ) ( ( ruleQualifiedCodeId ) ) )
            // InternalClassroomDsl.g:1240:3: otherlv_0= 'power' ( (lv_command_1_0= rulePowerCommand ) ) ( ( ruleQualifiedCodeId ) )
            {
            otherlv_0=(Token)match(input,37,FOLLOW_33); 

            			newLeafNode(otherlv_0, grammarAccess.getPowerActionAccess().getPowerKeyword_0());
            		
            // InternalClassroomDsl.g:1244:3: ( (lv_command_1_0= rulePowerCommand ) )
            // InternalClassroomDsl.g:1245:4: (lv_command_1_0= rulePowerCommand )
            {
            // InternalClassroomDsl.g:1245:4: (lv_command_1_0= rulePowerCommand )
            // InternalClassroomDsl.g:1246:5: lv_command_1_0= rulePowerCommand
            {

            					newCompositeNode(grammarAccess.getPowerActionAccess().getCommandPowerCommandEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_6);
            lv_command_1_0=rulePowerCommand();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getPowerActionRule());
            					}
            					set(
            						current,
            						"command",
            						lv_command_1_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.PowerCommand");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1263:3: ( ( ruleQualifiedCodeId ) )
            // InternalClassroomDsl.g:1264:4: ( ruleQualifiedCodeId )
            {
            // InternalClassroomDsl.g:1264:4: ( ruleQualifiedCodeId )
            // InternalClassroomDsl.g:1265:5: ruleQualifiedCodeId
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPowerActionRule());
            					}
            				

            					newCompositeNode(grammarAccess.getPowerActionAccess().getEquipmentEquipmentCrossReference_2_0());
            				
            pushFollow(FOLLOW_2);
            ruleQualifiedCodeId();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePowerAction"


    // $ANTLR start "entryRuleSetHvacModeAction"
    // InternalClassroomDsl.g:1283:1: entryRuleSetHvacModeAction returns [EObject current=null] : iv_ruleSetHvacModeAction= ruleSetHvacModeAction EOF ;
    public final EObject entryRuleSetHvacModeAction() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSetHvacModeAction = null;


        try {
            // InternalClassroomDsl.g:1283:58: (iv_ruleSetHvacModeAction= ruleSetHvacModeAction EOF )
            // InternalClassroomDsl.g:1284:2: iv_ruleSetHvacModeAction= ruleSetHvacModeAction EOF
            {
             newCompositeNode(grammarAccess.getSetHvacModeActionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSetHvacModeAction=ruleSetHvacModeAction();

            state._fsp--;

             current =iv_ruleSetHvacModeAction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSetHvacModeAction"


    // $ANTLR start "ruleSetHvacModeAction"
    // InternalClassroomDsl.g:1290:1: ruleSetHvacModeAction returns [EObject current=null] : (otherlv_0= 'set' ( ( ruleQualifiedCodeId ) ) otherlv_2= 'mode' ( (lv_targetMode_3_0= ruleHvacMode ) ) ) ;
    public final EObject ruleSetHvacModeAction() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Enumerator lv_targetMode_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1296:2: ( (otherlv_0= 'set' ( ( ruleQualifiedCodeId ) ) otherlv_2= 'mode' ( (lv_targetMode_3_0= ruleHvacMode ) ) ) )
            // InternalClassroomDsl.g:1297:2: (otherlv_0= 'set' ( ( ruleQualifiedCodeId ) ) otherlv_2= 'mode' ( (lv_targetMode_3_0= ruleHvacMode ) ) )
            {
            // InternalClassroomDsl.g:1297:2: (otherlv_0= 'set' ( ( ruleQualifiedCodeId ) ) otherlv_2= 'mode' ( (lv_targetMode_3_0= ruleHvacMode ) ) )
            // InternalClassroomDsl.g:1298:3: otherlv_0= 'set' ( ( ruleQualifiedCodeId ) ) otherlv_2= 'mode' ( (lv_targetMode_3_0= ruleHvacMode ) )
            {
            otherlv_0=(Token)match(input,38,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getSetHvacModeActionAccess().getSetKeyword_0());
            		
            // InternalClassroomDsl.g:1302:3: ( ( ruleQualifiedCodeId ) )
            // InternalClassroomDsl.g:1303:4: ( ruleQualifiedCodeId )
            {
            // InternalClassroomDsl.g:1303:4: ( ruleQualifiedCodeId )
            // InternalClassroomDsl.g:1304:5: ruleQualifiedCodeId
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetHvacModeActionRule());
            					}
            				

            					newCompositeNode(grammarAccess.getSetHvacModeActionAccess().getEquipmentEquipmentCrossReference_1_0());
            				
            pushFollow(FOLLOW_34);
            ruleQualifiedCodeId();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,21,FOLLOW_15); 

            			newLeafNode(otherlv_2, grammarAccess.getSetHvacModeActionAccess().getModeKeyword_2());
            		
            // InternalClassroomDsl.g:1322:3: ( (lv_targetMode_3_0= ruleHvacMode ) )
            // InternalClassroomDsl.g:1323:4: (lv_targetMode_3_0= ruleHvacMode )
            {
            // InternalClassroomDsl.g:1323:4: (lv_targetMode_3_0= ruleHvacMode )
            // InternalClassroomDsl.g:1324:5: lv_targetMode_3_0= ruleHvacMode
            {

            					newCompositeNode(grammarAccess.getSetHvacModeActionAccess().getTargetModeHvacModeEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_targetMode_3_0=ruleHvacMode();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSetHvacModeActionRule());
            					}
            					set(
            						current,
            						"targetMode",
            						lv_targetMode_3_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.HvacMode");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSetHvacModeAction"


    // $ANTLR start "entryRuleNotifyAction"
    // InternalClassroomDsl.g:1345:1: entryRuleNotifyAction returns [EObject current=null] : iv_ruleNotifyAction= ruleNotifyAction EOF ;
    public final EObject entryRuleNotifyAction() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNotifyAction = null;


        try {
            // InternalClassroomDsl.g:1345:53: (iv_ruleNotifyAction= ruleNotifyAction EOF )
            // InternalClassroomDsl.g:1346:2: iv_ruleNotifyAction= ruleNotifyAction EOF
            {
             newCompositeNode(grammarAccess.getNotifyActionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNotifyAction=ruleNotifyAction();

            state._fsp--;

             current =iv_ruleNotifyAction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNotifyAction"


    // $ANTLR start "ruleNotifyAction"
    // InternalClassroomDsl.g:1352:1: ruleNotifyAction returns [EObject current=null] : (otherlv_0= 'notify' ( (lv_message_1_0= RULE_STRING ) ) ) ;
    public final EObject ruleNotifyAction() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_message_1_0=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1358:2: ( (otherlv_0= 'notify' ( (lv_message_1_0= RULE_STRING ) ) ) )
            // InternalClassroomDsl.g:1359:2: (otherlv_0= 'notify' ( (lv_message_1_0= RULE_STRING ) ) )
            {
            // InternalClassroomDsl.g:1359:2: (otherlv_0= 'notify' ( (lv_message_1_0= RULE_STRING ) ) )
            // InternalClassroomDsl.g:1360:3: otherlv_0= 'notify' ( (lv_message_1_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,39,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getNotifyActionAccess().getNotifyKeyword_0());
            		
            // InternalClassroomDsl.g:1364:3: ( (lv_message_1_0= RULE_STRING ) )
            // InternalClassroomDsl.g:1365:4: (lv_message_1_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:1365:4: (lv_message_1_0= RULE_STRING )
            // InternalClassroomDsl.g:1366:5: lv_message_1_0= RULE_STRING
            {
            lv_message_1_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_message_1_0, grammarAccess.getNotifyActionAccess().getMessageSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getNotifyActionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"message",
            						lv_message_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNotifyAction"


    // $ANTLR start "entryRuleSimulation"
    // InternalClassroomDsl.g:1386:1: entryRuleSimulation returns [EObject current=null] : iv_ruleSimulation= ruleSimulation EOF ;
    public final EObject entryRuleSimulation() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSimulation = null;


        try {
            // InternalClassroomDsl.g:1386:51: (iv_ruleSimulation= ruleSimulation EOF )
            // InternalClassroomDsl.g:1387:2: iv_ruleSimulation= ruleSimulation EOF
            {
             newCompositeNode(grammarAccess.getSimulationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSimulation=ruleSimulation();

            state._fsp--;

             current =iv_ruleSimulation; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSimulation"


    // $ANTLR start "ruleSimulation"
    // InternalClassroomDsl.g:1393:1: ruleSimulation returns [EObject current=null] : (otherlv_0= 'simulation' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'classroom' ( ( ruleCodeId ) ) otherlv_4= 'start' ( (lv_startMinute_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_durationMinutes_7_0= ruleEInt ) ) (otherlv_8= 'step' ( (lv_stepMinutes_9_0= ruleEInt ) ) )? ) ;
    public final EObject ruleSimulation() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        AntlrDatatypeRuleToken lv_startMinute_5_0 = null;

        AntlrDatatypeRuleToken lv_durationMinutes_7_0 = null;

        AntlrDatatypeRuleToken lv_stepMinutes_9_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1399:2: ( (otherlv_0= 'simulation' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'classroom' ( ( ruleCodeId ) ) otherlv_4= 'start' ( (lv_startMinute_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_durationMinutes_7_0= ruleEInt ) ) (otherlv_8= 'step' ( (lv_stepMinutes_9_0= ruleEInt ) ) )? ) )
            // InternalClassroomDsl.g:1400:2: (otherlv_0= 'simulation' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'classroom' ( ( ruleCodeId ) ) otherlv_4= 'start' ( (lv_startMinute_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_durationMinutes_7_0= ruleEInt ) ) (otherlv_8= 'step' ( (lv_stepMinutes_9_0= ruleEInt ) ) )? )
            {
            // InternalClassroomDsl.g:1400:2: (otherlv_0= 'simulation' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'classroom' ( ( ruleCodeId ) ) otherlv_4= 'start' ( (lv_startMinute_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_durationMinutes_7_0= ruleEInt ) ) (otherlv_8= 'step' ( (lv_stepMinutes_9_0= ruleEInt ) ) )? )
            // InternalClassroomDsl.g:1401:3: otherlv_0= 'simulation' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'classroom' ( ( ruleCodeId ) ) otherlv_4= 'start' ( (lv_startMinute_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_durationMinutes_7_0= ruleEInt ) ) (otherlv_8= 'step' ( (lv_stepMinutes_9_0= ruleEInt ) ) )?
            {
            otherlv_0=(Token)match(input,40,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getSimulationAccess().getSimulationKeyword_0());
            		
            // InternalClassroomDsl.g:1405:3: ( (lv_name_1_0= RULE_STRING ) )
            // InternalClassroomDsl.g:1406:4: (lv_name_1_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:1406:4: (lv_name_1_0= RULE_STRING )
            // InternalClassroomDsl.g:1407:5: lv_name_1_0= RULE_STRING
            {
            lv_name_1_0=(Token)match(input,RULE_STRING,FOLLOW_35); 

            					newLeafNode(lv_name_1_0, grammarAccess.getSimulationAccess().getNameSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSimulationRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,14,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getSimulationAccess().getClassroomKeyword_2());
            		
            // InternalClassroomDsl.g:1427:3: ( ( ruleCodeId ) )
            // InternalClassroomDsl.g:1428:4: ( ruleCodeId )
            {
            // InternalClassroomDsl.g:1428:4: ( ruleCodeId )
            // InternalClassroomDsl.g:1429:5: ruleCodeId
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSimulationRule());
            					}
            				

            					newCompositeNode(grammarAccess.getSimulationAccess().getClassroomClassroomCrossReference_3_0());
            				
            pushFollow(FOLLOW_36);
            ruleCodeId();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,41,FOLLOW_8); 

            			newLeafNode(otherlv_4, grammarAccess.getSimulationAccess().getStartKeyword_4());
            		
            // InternalClassroomDsl.g:1447:3: ( (lv_startMinute_5_0= ruleEInt ) )
            // InternalClassroomDsl.g:1448:4: (lv_startMinute_5_0= ruleEInt )
            {
            // InternalClassroomDsl.g:1448:4: (lv_startMinute_5_0= ruleEInt )
            // InternalClassroomDsl.g:1449:5: lv_startMinute_5_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getSimulationAccess().getStartMinuteEIntParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_37);
            lv_startMinute_5_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSimulationRule());
            					}
            					set(
            						current,
            						"startMinute",
            						lv_startMinute_5_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,42,FOLLOW_8); 

            			newLeafNode(otherlv_6, grammarAccess.getSimulationAccess().getDurationKeyword_6());
            		
            // InternalClassroomDsl.g:1470:3: ( (lv_durationMinutes_7_0= ruleEInt ) )
            // InternalClassroomDsl.g:1471:4: (lv_durationMinutes_7_0= ruleEInt )
            {
            // InternalClassroomDsl.g:1471:4: (lv_durationMinutes_7_0= ruleEInt )
            // InternalClassroomDsl.g:1472:5: lv_durationMinutes_7_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getSimulationAccess().getDurationMinutesEIntParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_38);
            lv_durationMinutes_7_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSimulationRule());
            					}
            					set(
            						current,
            						"durationMinutes",
            						lv_durationMinutes_7_0,
            						"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1489:3: (otherlv_8= 'step' ( (lv_stepMinutes_9_0= ruleEInt ) ) )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==43) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalClassroomDsl.g:1490:4: otherlv_8= 'step' ( (lv_stepMinutes_9_0= ruleEInt ) )
                    {
                    otherlv_8=(Token)match(input,43,FOLLOW_8); 

                    				newLeafNode(otherlv_8, grammarAccess.getSimulationAccess().getStepKeyword_8_0());
                    			
                    // InternalClassroomDsl.g:1494:4: ( (lv_stepMinutes_9_0= ruleEInt ) )
                    // InternalClassroomDsl.g:1495:5: (lv_stepMinutes_9_0= ruleEInt )
                    {
                    // InternalClassroomDsl.g:1495:5: (lv_stepMinutes_9_0= ruleEInt )
                    // InternalClassroomDsl.g:1496:6: lv_stepMinutes_9_0= ruleEInt
                    {

                    						newCompositeNode(grammarAccess.getSimulationAccess().getStepMinutesEIntParserRuleCall_8_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_stepMinutes_9_0=ruleEInt();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getSimulationRule());
                    						}
                    						set(
                    							current,
                    							"stepMinutes",
                    							lv_stepMinutes_9_0,
                    							"cmp453.group26.classroom.dsl.ClassroomDsl.EInt");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSimulation"


    // $ANTLR start "entryRuleCodeId"
    // InternalClassroomDsl.g:1518:1: entryRuleCodeId returns [String current=null] : iv_ruleCodeId= ruleCodeId EOF ;
    public final String entryRuleCodeId() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleCodeId = null;


        try {
            // InternalClassroomDsl.g:1518:46: (iv_ruleCodeId= ruleCodeId EOF )
            // InternalClassroomDsl.g:1519:2: iv_ruleCodeId= ruleCodeId EOF
            {
             newCompositeNode(grammarAccess.getCodeIdRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCodeId=ruleCodeId();

            state._fsp--;

             current =iv_ruleCodeId.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCodeId"


    // $ANTLR start "ruleCodeId"
    // InternalClassroomDsl.g:1525:1: ruleCodeId returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )* ) ;
    public final AntlrDatatypeRuleToken ruleCodeId() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_ID_0=null;
        Token kw=null;
        Token this_ID_2=null;
        Token this_INT_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1531:2: ( (this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )* ) )
            // InternalClassroomDsl.g:1532:2: (this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )* )
            {
            // InternalClassroomDsl.g:1532:2: (this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )* )
            // InternalClassroomDsl.g:1533:3: this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )*
            {
            this_ID_0=(Token)match(input,RULE_ID,FOLLOW_39); 

            			current.merge(this_ID_0);
            		

            			newLeafNode(this_ID_0, grammarAccess.getCodeIdAccess().getIDTerminalRuleCall_0());
            		
            // InternalClassroomDsl.g:1540:3: (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )*
            loop17:
            do {
                int alt17=2;
                int LA17_0 = input.LA(1);

                if ( (LA17_0==44) ) {
                    alt17=1;
                }


                switch (alt17) {
            	case 1 :
            	    // InternalClassroomDsl.g:1541:4: kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT )
            	    {
            	    kw=(Token)match(input,44,FOLLOW_40); 

            	    				current.merge(kw);
            	    				newLeafNode(kw, grammarAccess.getCodeIdAccess().getHyphenMinusKeyword_1_0());
            	    			
            	    // InternalClassroomDsl.g:1546:4: (this_ID_2= RULE_ID | this_INT_3= RULE_INT )
            	    int alt16=2;
            	    int LA16_0 = input.LA(1);

            	    if ( (LA16_0==RULE_ID) ) {
            	        alt16=1;
            	    }
            	    else if ( (LA16_0==RULE_INT) ) {
            	        alt16=2;
            	    }
            	    else {
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 16, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt16) {
            	        case 1 :
            	            // InternalClassroomDsl.g:1547:5: this_ID_2= RULE_ID
            	            {
            	            this_ID_2=(Token)match(input,RULE_ID,FOLLOW_39); 

            	            					current.merge(this_ID_2);
            	            				

            	            					newLeafNode(this_ID_2, grammarAccess.getCodeIdAccess().getIDTerminalRuleCall_1_1_0());
            	            				

            	            }
            	            break;
            	        case 2 :
            	            // InternalClassroomDsl.g:1555:5: this_INT_3= RULE_INT
            	            {
            	            this_INT_3=(Token)match(input,RULE_INT,FOLLOW_39); 

            	            					current.merge(this_INT_3);
            	            				

            	            					newLeafNode(this_INT_3, grammarAccess.getCodeIdAccess().getINTTerminalRuleCall_1_1_1());
            	            				

            	            }
            	            break;

            	    }


            	    }
            	    break;

            	default :
            	    break loop17;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCodeId"


    // $ANTLR start "entryRuleQualifiedCodeId"
    // InternalClassroomDsl.g:1568:1: entryRuleQualifiedCodeId returns [String current=null] : iv_ruleQualifiedCodeId= ruleQualifiedCodeId EOF ;
    public final String entryRuleQualifiedCodeId() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleQualifiedCodeId = null;


        try {
            // InternalClassroomDsl.g:1568:55: (iv_ruleQualifiedCodeId= ruleQualifiedCodeId EOF )
            // InternalClassroomDsl.g:1569:2: iv_ruleQualifiedCodeId= ruleQualifiedCodeId EOF
            {
             newCompositeNode(grammarAccess.getQualifiedCodeIdRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleQualifiedCodeId=ruleQualifiedCodeId();

            state._fsp--;

             current =iv_ruleQualifiedCodeId.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleQualifiedCodeId"


    // $ANTLR start "ruleQualifiedCodeId"
    // InternalClassroomDsl.g:1575:1: ruleQualifiedCodeId returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_CodeId_0= ruleCodeId (kw= '.' this_CodeId_2= ruleCodeId )* ) ;
    public final AntlrDatatypeRuleToken ruleQualifiedCodeId() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        AntlrDatatypeRuleToken this_CodeId_0 = null;

        AntlrDatatypeRuleToken this_CodeId_2 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1581:2: ( (this_CodeId_0= ruleCodeId (kw= '.' this_CodeId_2= ruleCodeId )* ) )
            // InternalClassroomDsl.g:1582:2: (this_CodeId_0= ruleCodeId (kw= '.' this_CodeId_2= ruleCodeId )* )
            {
            // InternalClassroomDsl.g:1582:2: (this_CodeId_0= ruleCodeId (kw= '.' this_CodeId_2= ruleCodeId )* )
            // InternalClassroomDsl.g:1583:3: this_CodeId_0= ruleCodeId (kw= '.' this_CodeId_2= ruleCodeId )*
            {

            			newCompositeNode(grammarAccess.getQualifiedCodeIdAccess().getCodeIdParserRuleCall_0());
            		
            pushFollow(FOLLOW_41);
            this_CodeId_0=ruleCodeId();

            state._fsp--;


            			current.merge(this_CodeId_0);
            		

            			afterParserOrEnumRuleCall();
            		
            // InternalClassroomDsl.g:1593:3: (kw= '.' this_CodeId_2= ruleCodeId )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( (LA18_0==45) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalClassroomDsl.g:1594:4: kw= '.' this_CodeId_2= ruleCodeId
            	    {
            	    kw=(Token)match(input,45,FOLLOW_6); 

            	    				current.merge(kw);
            	    				newLeafNode(kw, grammarAccess.getQualifiedCodeIdAccess().getFullStopKeyword_1_0());
            	    			

            	    				newCompositeNode(grammarAccess.getQualifiedCodeIdAccess().getCodeIdParserRuleCall_1_1());
            	    			
            	    pushFollow(FOLLOW_41);
            	    this_CodeId_2=ruleCodeId();

            	    state._fsp--;


            	    				current.merge(this_CodeId_2);
            	    			

            	    				afterParserOrEnumRuleCall();
            	    			

            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleQualifiedCodeId"


    // $ANTLR start "entryRuleEInt"
    // InternalClassroomDsl.g:1614:1: entryRuleEInt returns [String current=null] : iv_ruleEInt= ruleEInt EOF ;
    public final String entryRuleEInt() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEInt = null;


        try {
            // InternalClassroomDsl.g:1614:44: (iv_ruleEInt= ruleEInt EOF )
            // InternalClassroomDsl.g:1615:2: iv_ruleEInt= ruleEInt EOF
            {
             newCompositeNode(grammarAccess.getEIntRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEInt=ruleEInt();

            state._fsp--;

             current =iv_ruleEInt.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEInt"


    // $ANTLR start "ruleEInt"
    // InternalClassroomDsl.g:1621:1: ruleEInt returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleEInt() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1627:2: ( ( (kw= '-' )? this_INT_1= RULE_INT ) )
            // InternalClassroomDsl.g:1628:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            {
            // InternalClassroomDsl.g:1628:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            // InternalClassroomDsl.g:1629:3: (kw= '-' )? this_INT_1= RULE_INT
            {
            // InternalClassroomDsl.g:1629:3: (kw= '-' )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==44) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalClassroomDsl.g:1630:4: kw= '-'
                    {
                    kw=(Token)match(input,44,FOLLOW_42); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEIntAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_2); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getEIntAccess().getINTTerminalRuleCall_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEInt"


    // $ANTLR start "entryRuleEDouble"
    // InternalClassroomDsl.g:1647:1: entryRuleEDouble returns [String current=null] : iv_ruleEDouble= ruleEDouble EOF ;
    public final String entryRuleEDouble() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEDouble = null;


        try {
            // InternalClassroomDsl.g:1647:47: (iv_ruleEDouble= ruleEDouble EOF )
            // InternalClassroomDsl.g:1648:2: iv_ruleEDouble= ruleEDouble EOF
            {
             newCompositeNode(grammarAccess.getEDoubleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEDouble=ruleEDouble();

            state._fsp--;

             current =iv_ruleEDouble.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEDouble"


    // $ANTLR start "ruleEDouble"
    // InternalClassroomDsl.g:1654:1: ruleEDouble returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) ;
    public final AntlrDatatypeRuleToken ruleEDouble() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;
        Token this_INT_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1660:2: ( ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) )
            // InternalClassroomDsl.g:1661:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            {
            // InternalClassroomDsl.g:1661:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            // InternalClassroomDsl.g:1662:3: (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )?
            {
            // InternalClassroomDsl.g:1662:3: (kw= '-' )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==44) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalClassroomDsl.g:1663:4: kw= '-'
                    {
                    kw=(Token)match(input,44,FOLLOW_42); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_41); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_1());
            		
            // InternalClassroomDsl.g:1676:3: (kw= '.' this_INT_3= RULE_INT )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==45) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalClassroomDsl.g:1677:4: kw= '.' this_INT_3= RULE_INT
                    {
                    kw=(Token)match(input,45,FOLLOW_42); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEDoubleAccess().getFullStopKeyword_2_0());
                    			
                    this_INT_3=(Token)match(input,RULE_INT,FOLLOW_2); 

                    				current.merge(this_INT_3);
                    			

                    				newLeafNode(this_INT_3, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_2_1());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEDouble"


    // $ANTLR start "ruleOperationalState"
    // InternalClassroomDsl.g:1694:1: ruleOperationalState returns [Enumerator current=null] : ( (enumLiteral_0= 'ACTIVE' ) | (enumLiteral_1= 'INACTIVE' ) ) ;
    public final Enumerator ruleOperationalState() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1700:2: ( ( (enumLiteral_0= 'ACTIVE' ) | (enumLiteral_1= 'INACTIVE' ) ) )
            // InternalClassroomDsl.g:1701:2: ( (enumLiteral_0= 'ACTIVE' ) | (enumLiteral_1= 'INACTIVE' ) )
            {
            // InternalClassroomDsl.g:1701:2: ( (enumLiteral_0= 'ACTIVE' ) | (enumLiteral_1= 'INACTIVE' ) )
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==46) ) {
                alt22=1;
            }
            else if ( (LA22_0==47) ) {
                alt22=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 22, 0, input);

                throw nvae;
            }
            switch (alt22) {
                case 1 :
                    // InternalClassroomDsl.g:1702:3: (enumLiteral_0= 'ACTIVE' )
                    {
                    // InternalClassroomDsl.g:1702:3: (enumLiteral_0= 'ACTIVE' )
                    // InternalClassroomDsl.g:1703:4: enumLiteral_0= 'ACTIVE'
                    {
                    enumLiteral_0=(Token)match(input,46,FOLLOW_2); 

                    				current = grammarAccess.getOperationalStateAccess().getACTIVEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getOperationalStateAccess().getACTIVEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1710:3: (enumLiteral_1= 'INACTIVE' )
                    {
                    // InternalClassroomDsl.g:1710:3: (enumLiteral_1= 'INACTIVE' )
                    // InternalClassroomDsl.g:1711:4: enumLiteral_1= 'INACTIVE'
                    {
                    enumLiteral_1=(Token)match(input,47,FOLLOW_2); 

                    				current = grammarAccess.getOperationalStateAccess().getINACTIVEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getOperationalStateAccess().getINACTIVEEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOperationalState"


    // $ANTLR start "ruleSensorType"
    // InternalClassroomDsl.g:1721:1: ruleSensorType returns [Enumerator current=null] : ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) ) ;
    public final Enumerator ruleSensorType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1727:2: ( ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) ) )
            // InternalClassroomDsl.g:1728:2: ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) )
            {
            // InternalClassroomDsl.g:1728:2: ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) )
            int alt23=3;
            switch ( input.LA(1) ) {
            case 48:
                {
                alt23=1;
                }
                break;
            case 49:
                {
                alt23=2;
                }
                break;
            case 50:
                {
                alt23=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 23, 0, input);

                throw nvae;
            }

            switch (alt23) {
                case 1 :
                    // InternalClassroomDsl.g:1729:3: (enumLiteral_0= 'OCCUPANCY' )
                    {
                    // InternalClassroomDsl.g:1729:3: (enumLiteral_0= 'OCCUPANCY' )
                    // InternalClassroomDsl.g:1730:4: enumLiteral_0= 'OCCUPANCY'
                    {
                    enumLiteral_0=(Token)match(input,48,FOLLOW_2); 

                    				current = grammarAccess.getSensorTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getSensorTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1737:3: (enumLiteral_1= 'TEMPERATURE' )
                    {
                    // InternalClassroomDsl.g:1737:3: (enumLiteral_1= 'TEMPERATURE' )
                    // InternalClassroomDsl.g:1738:4: enumLiteral_1= 'TEMPERATURE'
                    {
                    enumLiteral_1=(Token)match(input,49,FOLLOW_2); 

                    				current = grammarAccess.getSensorTypeAccess().getTEMPERATUREEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getSensorTypeAccess().getTEMPERATUREEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1745:3: (enumLiteral_2= 'ILLUMINANCE' )
                    {
                    // InternalClassroomDsl.g:1745:3: (enumLiteral_2= 'ILLUMINANCE' )
                    // InternalClassroomDsl.g:1746:4: enumLiteral_2= 'ILLUMINANCE'
                    {
                    enumLiteral_2=(Token)match(input,50,FOLLOW_2); 

                    				current = grammarAccess.getSensorTypeAccess().getILLUMINANCEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getSensorTypeAccess().getILLUMINANCEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSensorType"


    // $ANTLR start "ruleMetricType"
    // InternalClassroomDsl.g:1756:1: ruleMetricType returns [Enumerator current=null] : ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'OCCUPANCY_PERCENT' ) | (enumLiteral_2= 'TEMPERATURE' ) | (enumLiteral_3= 'ILLUMINANCE' ) ) ;
    public final Enumerator ruleMetricType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1762:2: ( ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'OCCUPANCY_PERCENT' ) | (enumLiteral_2= 'TEMPERATURE' ) | (enumLiteral_3= 'ILLUMINANCE' ) ) )
            // InternalClassroomDsl.g:1763:2: ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'OCCUPANCY_PERCENT' ) | (enumLiteral_2= 'TEMPERATURE' ) | (enumLiteral_3= 'ILLUMINANCE' ) )
            {
            // InternalClassroomDsl.g:1763:2: ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'OCCUPANCY_PERCENT' ) | (enumLiteral_2= 'TEMPERATURE' ) | (enumLiteral_3= 'ILLUMINANCE' ) )
            int alt24=4;
            switch ( input.LA(1) ) {
            case 48:
                {
                alt24=1;
                }
                break;
            case 51:
                {
                alt24=2;
                }
                break;
            case 49:
                {
                alt24=3;
                }
                break;
            case 50:
                {
                alt24=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 24, 0, input);

                throw nvae;
            }

            switch (alt24) {
                case 1 :
                    // InternalClassroomDsl.g:1764:3: (enumLiteral_0= 'OCCUPANCY' )
                    {
                    // InternalClassroomDsl.g:1764:3: (enumLiteral_0= 'OCCUPANCY' )
                    // InternalClassroomDsl.g:1765:4: enumLiteral_0= 'OCCUPANCY'
                    {
                    enumLiteral_0=(Token)match(input,48,FOLLOW_2); 

                    				current = grammarAccess.getMetricTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getMetricTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1772:3: (enumLiteral_1= 'OCCUPANCY_PERCENT' )
                    {
                    // InternalClassroomDsl.g:1772:3: (enumLiteral_1= 'OCCUPANCY_PERCENT' )
                    // InternalClassroomDsl.g:1773:4: enumLiteral_1= 'OCCUPANCY_PERCENT'
                    {
                    enumLiteral_1=(Token)match(input,51,FOLLOW_2); 

                    				current = grammarAccess.getMetricTypeAccess().getOCCUPANCY_PERCENTEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getMetricTypeAccess().getOCCUPANCY_PERCENTEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1780:3: (enumLiteral_2= 'TEMPERATURE' )
                    {
                    // InternalClassroomDsl.g:1780:3: (enumLiteral_2= 'TEMPERATURE' )
                    // InternalClassroomDsl.g:1781:4: enumLiteral_2= 'TEMPERATURE'
                    {
                    enumLiteral_2=(Token)match(input,49,FOLLOW_2); 

                    				current = grammarAccess.getMetricTypeAccess().getTEMPERATUREEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getMetricTypeAccess().getTEMPERATUREEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:1788:3: (enumLiteral_3= 'ILLUMINANCE' )
                    {
                    // InternalClassroomDsl.g:1788:3: (enumLiteral_3= 'ILLUMINANCE' )
                    // InternalClassroomDsl.g:1789:4: enumLiteral_3= 'ILLUMINANCE'
                    {
                    enumLiteral_3=(Token)match(input,50,FOLLOW_2); 

                    				current = grammarAccess.getMetricTypeAccess().getILLUMINANCEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getMetricTypeAccess().getILLUMINANCEEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMetricType"


    // $ANTLR start "ruleDayOfWeek"
    // InternalClassroomDsl.g:1799:1: ruleDayOfWeek returns [Enumerator current=null] : ( (enumLiteral_0= 'MONDAY' ) | (enumLiteral_1= 'TUESDAY' ) | (enumLiteral_2= 'WEDNESDAY' ) | (enumLiteral_3= 'THURSDAY' ) | (enumLiteral_4= 'FRIDAY' ) | (enumLiteral_5= 'SATURDAY' ) | (enumLiteral_6= 'SUNDAY' ) ) ;
    public final Enumerator ruleDayOfWeek() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1805:2: ( ( (enumLiteral_0= 'MONDAY' ) | (enumLiteral_1= 'TUESDAY' ) | (enumLiteral_2= 'WEDNESDAY' ) | (enumLiteral_3= 'THURSDAY' ) | (enumLiteral_4= 'FRIDAY' ) | (enumLiteral_5= 'SATURDAY' ) | (enumLiteral_6= 'SUNDAY' ) ) )
            // InternalClassroomDsl.g:1806:2: ( (enumLiteral_0= 'MONDAY' ) | (enumLiteral_1= 'TUESDAY' ) | (enumLiteral_2= 'WEDNESDAY' ) | (enumLiteral_3= 'THURSDAY' ) | (enumLiteral_4= 'FRIDAY' ) | (enumLiteral_5= 'SATURDAY' ) | (enumLiteral_6= 'SUNDAY' ) )
            {
            // InternalClassroomDsl.g:1806:2: ( (enumLiteral_0= 'MONDAY' ) | (enumLiteral_1= 'TUESDAY' ) | (enumLiteral_2= 'WEDNESDAY' ) | (enumLiteral_3= 'THURSDAY' ) | (enumLiteral_4= 'FRIDAY' ) | (enumLiteral_5= 'SATURDAY' ) | (enumLiteral_6= 'SUNDAY' ) )
            int alt25=7;
            switch ( input.LA(1) ) {
            case 52:
                {
                alt25=1;
                }
                break;
            case 53:
                {
                alt25=2;
                }
                break;
            case 54:
                {
                alt25=3;
                }
                break;
            case 55:
                {
                alt25=4;
                }
                break;
            case 56:
                {
                alt25=5;
                }
                break;
            case 57:
                {
                alt25=6;
                }
                break;
            case 58:
                {
                alt25=7;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 25, 0, input);

                throw nvae;
            }

            switch (alt25) {
                case 1 :
                    // InternalClassroomDsl.g:1807:3: (enumLiteral_0= 'MONDAY' )
                    {
                    // InternalClassroomDsl.g:1807:3: (enumLiteral_0= 'MONDAY' )
                    // InternalClassroomDsl.g:1808:4: enumLiteral_0= 'MONDAY'
                    {
                    enumLiteral_0=(Token)match(input,52,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getMONDAYEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getDayOfWeekAccess().getMONDAYEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1815:3: (enumLiteral_1= 'TUESDAY' )
                    {
                    // InternalClassroomDsl.g:1815:3: (enumLiteral_1= 'TUESDAY' )
                    // InternalClassroomDsl.g:1816:4: enumLiteral_1= 'TUESDAY'
                    {
                    enumLiteral_1=(Token)match(input,53,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getTUESDAYEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getDayOfWeekAccess().getTUESDAYEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1823:3: (enumLiteral_2= 'WEDNESDAY' )
                    {
                    // InternalClassroomDsl.g:1823:3: (enumLiteral_2= 'WEDNESDAY' )
                    // InternalClassroomDsl.g:1824:4: enumLiteral_2= 'WEDNESDAY'
                    {
                    enumLiteral_2=(Token)match(input,54,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getWEDNESDAYEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getDayOfWeekAccess().getWEDNESDAYEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:1831:3: (enumLiteral_3= 'THURSDAY' )
                    {
                    // InternalClassroomDsl.g:1831:3: (enumLiteral_3= 'THURSDAY' )
                    // InternalClassroomDsl.g:1832:4: enumLiteral_3= 'THURSDAY'
                    {
                    enumLiteral_3=(Token)match(input,55,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getTHURSDAYEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getDayOfWeekAccess().getTHURSDAYEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalClassroomDsl.g:1839:3: (enumLiteral_4= 'FRIDAY' )
                    {
                    // InternalClassroomDsl.g:1839:3: (enumLiteral_4= 'FRIDAY' )
                    // InternalClassroomDsl.g:1840:4: enumLiteral_4= 'FRIDAY'
                    {
                    enumLiteral_4=(Token)match(input,56,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getFRIDAYEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getDayOfWeekAccess().getFRIDAYEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalClassroomDsl.g:1847:3: (enumLiteral_5= 'SATURDAY' )
                    {
                    // InternalClassroomDsl.g:1847:3: (enumLiteral_5= 'SATURDAY' )
                    // InternalClassroomDsl.g:1848:4: enumLiteral_5= 'SATURDAY'
                    {
                    enumLiteral_5=(Token)match(input,57,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getSATURDAYEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getDayOfWeekAccess().getSATURDAYEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalClassroomDsl.g:1855:3: (enumLiteral_6= 'SUNDAY' )
                    {
                    // InternalClassroomDsl.g:1855:3: (enumLiteral_6= 'SUNDAY' )
                    // InternalClassroomDsl.g:1856:4: enumLiteral_6= 'SUNDAY'
                    {
                    enumLiteral_6=(Token)match(input,58,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getSUNDAYEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getDayOfWeekAccess().getSUNDAYEnumLiteralDeclaration_6());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDayOfWeek"


    // $ANTLR start "ruleHvacMode"
    // InternalClassroomDsl.g:1866:1: ruleHvacMode returns [Enumerator current=null] : ( (enumLiteral_0= 'OFF' ) | (enumLiteral_1= 'HEATING' ) | (enumLiteral_2= 'COOLING' ) | (enumLiteral_3= 'AUTOMATIC' ) ) ;
    public final Enumerator ruleHvacMode() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1872:2: ( ( (enumLiteral_0= 'OFF' ) | (enumLiteral_1= 'HEATING' ) | (enumLiteral_2= 'COOLING' ) | (enumLiteral_3= 'AUTOMATIC' ) ) )
            // InternalClassroomDsl.g:1873:2: ( (enumLiteral_0= 'OFF' ) | (enumLiteral_1= 'HEATING' ) | (enumLiteral_2= 'COOLING' ) | (enumLiteral_3= 'AUTOMATIC' ) )
            {
            // InternalClassroomDsl.g:1873:2: ( (enumLiteral_0= 'OFF' ) | (enumLiteral_1= 'HEATING' ) | (enumLiteral_2= 'COOLING' ) | (enumLiteral_3= 'AUTOMATIC' ) )
            int alt26=4;
            switch ( input.LA(1) ) {
            case 59:
                {
                alt26=1;
                }
                break;
            case 60:
                {
                alt26=2;
                }
                break;
            case 61:
                {
                alt26=3;
                }
                break;
            case 62:
                {
                alt26=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 26, 0, input);

                throw nvae;
            }

            switch (alt26) {
                case 1 :
                    // InternalClassroomDsl.g:1874:3: (enumLiteral_0= 'OFF' )
                    {
                    // InternalClassroomDsl.g:1874:3: (enumLiteral_0= 'OFF' )
                    // InternalClassroomDsl.g:1875:4: enumLiteral_0= 'OFF'
                    {
                    enumLiteral_0=(Token)match(input,59,FOLLOW_2); 

                    				current = grammarAccess.getHvacModeAccess().getOFFEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getHvacModeAccess().getOFFEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1882:3: (enumLiteral_1= 'HEATING' )
                    {
                    // InternalClassroomDsl.g:1882:3: (enumLiteral_1= 'HEATING' )
                    // InternalClassroomDsl.g:1883:4: enumLiteral_1= 'HEATING'
                    {
                    enumLiteral_1=(Token)match(input,60,FOLLOW_2); 

                    				current = grammarAccess.getHvacModeAccess().getHEATINGEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getHvacModeAccess().getHEATINGEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1890:3: (enumLiteral_2= 'COOLING' )
                    {
                    // InternalClassroomDsl.g:1890:3: (enumLiteral_2= 'COOLING' )
                    // InternalClassroomDsl.g:1891:4: enumLiteral_2= 'COOLING'
                    {
                    enumLiteral_2=(Token)match(input,61,FOLLOW_2); 

                    				current = grammarAccess.getHvacModeAccess().getCOOLINGEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getHvacModeAccess().getCOOLINGEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:1898:3: (enumLiteral_3= 'AUTOMATIC' )
                    {
                    // InternalClassroomDsl.g:1898:3: (enumLiteral_3= 'AUTOMATIC' )
                    // InternalClassroomDsl.g:1899:4: enumLiteral_3= 'AUTOMATIC'
                    {
                    enumLiteral_3=(Token)match(input,62,FOLLOW_2); 

                    				current = grammarAccess.getHvacModeAccess().getAUTOMATICEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getHvacModeAccess().getAUTOMATICEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleHvacMode"


    // $ANTLR start "ruleComparisonOp"
    // InternalClassroomDsl.g:1909:1: ruleComparisonOp returns [Enumerator current=null] : ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) ) ;
    public final Enumerator ruleComparisonOp() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1915:2: ( ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) ) )
            // InternalClassroomDsl.g:1916:2: ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) )
            {
            // InternalClassroomDsl.g:1916:2: ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) )
            int alt27=3;
            switch ( input.LA(1) ) {
            case 63:
                {
                alt27=1;
                }
                break;
            case 64:
                {
                alt27=2;
                }
                break;
            case 65:
                {
                alt27=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 27, 0, input);

                throw nvae;
            }

            switch (alt27) {
                case 1 :
                    // InternalClassroomDsl.g:1917:3: (enumLiteral_0= '==' )
                    {
                    // InternalClassroomDsl.g:1917:3: (enumLiteral_0= '==' )
                    // InternalClassroomDsl.g:1918:4: enumLiteral_0= '=='
                    {
                    enumLiteral_0=(Token)match(input,63,FOLLOW_2); 

                    				current = grammarAccess.getComparisonOpAccess().getEQUALSEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getComparisonOpAccess().getEQUALSEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1925:3: (enumLiteral_1= '>' )
                    {
                    // InternalClassroomDsl.g:1925:3: (enumLiteral_1= '>' )
                    // InternalClassroomDsl.g:1926:4: enumLiteral_1= '>'
                    {
                    enumLiteral_1=(Token)match(input,64,FOLLOW_2); 

                    				current = grammarAccess.getComparisonOpAccess().getGREATER_THANEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getComparisonOpAccess().getGREATER_THANEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1933:3: (enumLiteral_2= '<' )
                    {
                    // InternalClassroomDsl.g:1933:3: (enumLiteral_2= '<' )
                    // InternalClassroomDsl.g:1934:4: enumLiteral_2= '<'
                    {
                    enumLiteral_2=(Token)match(input,65,FOLLOW_2); 

                    				current = grammarAccess.getComparisonOpAccess().getLESS_THANEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getComparisonOpAccess().getLESS_THANEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComparisonOp"


    // $ANTLR start "rulePowerCommand"
    // InternalClassroomDsl.g:1944:1: rulePowerCommand returns [Enumerator current=null] : ( (enumLiteral_0= 'TURN_ON' ) | (enumLiteral_1= 'TURN_OFF' ) ) ;
    public final Enumerator rulePowerCommand() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1950:2: ( ( (enumLiteral_0= 'TURN_ON' ) | (enumLiteral_1= 'TURN_OFF' ) ) )
            // InternalClassroomDsl.g:1951:2: ( (enumLiteral_0= 'TURN_ON' ) | (enumLiteral_1= 'TURN_OFF' ) )
            {
            // InternalClassroomDsl.g:1951:2: ( (enumLiteral_0= 'TURN_ON' ) | (enumLiteral_1= 'TURN_OFF' ) )
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==66) ) {
                alt28=1;
            }
            else if ( (LA28_0==67) ) {
                alt28=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 28, 0, input);

                throw nvae;
            }
            switch (alt28) {
                case 1 :
                    // InternalClassroomDsl.g:1952:3: (enumLiteral_0= 'TURN_ON' )
                    {
                    // InternalClassroomDsl.g:1952:3: (enumLiteral_0= 'TURN_ON' )
                    // InternalClassroomDsl.g:1953:4: enumLiteral_0= 'TURN_ON'
                    {
                    enumLiteral_0=(Token)match(input,66,FOLLOW_2); 

                    				current = grammarAccess.getPowerCommandAccess().getTURN_ONEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getPowerCommandAccess().getTURN_ONEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1960:3: (enumLiteral_1= 'TURN_OFF' )
                    {
                    // InternalClassroomDsl.g:1960:3: (enumLiteral_1= 'TURN_OFF' )
                    // InternalClassroomDsl.g:1961:4: enumLiteral_1= 'TURN_OFF'
                    {
                    enumLiteral_1=(Token)match(input,67,FOLLOW_2); 

                    				current = grammarAccess.getPowerCommandAccess().getTURN_OFFEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getPowerCommandAccess().getTURN_OFFEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePowerCommand"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000010104006000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000100000000040L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x00000000005A2000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000040002L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000C00000000000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000240002L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000200002L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x7800000000000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0007000000000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000010002000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x07F0000000000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000001400002000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x000F000000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000001800002000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x000000E000002000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x8000000000000000L,0x0000000000000003L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000200000002L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000000000000000L,0x000000000000000CL});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000040000000000L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000080000000002L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0000100000000002L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000000000000060L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000200000000002L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000000000000040L});

}