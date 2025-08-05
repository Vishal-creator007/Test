package com.avaya.startup.parser;

public class XMLConstants {
	
	/**File Extensions*/
	public static final String EXTENSION_WAVE = ".wav";
	
	/**String Constants*/
	public static final String SEPARATOR_EMPTY="";
	public static final String SEPARATOR_PIPE_WITH_SPACE = " | ";
	public static final String SEPARATOR_PIPE = "|";
	public static final String SEPARATOR_PIPE_SPLIT = "\\|";

	public static final String SEPARATOR_COMMA = ",";
	public static final String SEPARATOR_UNDERSCORE = "_";
	public static final String SEPARATOR_HYPHEN = "-";
	public static final String SEPARATOR_FORWARD_SLASH = "/";
	public static final String NA = "NA";
	public static final String EXTENSION_XML = ".xml";
	public static final String SEPARATOR_COLON = ":";

	
	public static final String VAR_COMPLEX_PHRASE = "phrase";
	public static final String VAR_COMPLEX_PHRASE_FIELD = "ph";
	
	/**Global properties**/
	public static final String AUDIO_LOCATION = "AudioLocation";
	public static final String STANDARD_AUDIO_LOCATION = "StandardAudioLocation";
	public static final String FLAT_FILE = "FlatFilePath";
	public static final String ENABLE_APP_TRACES = "EnableAppTraces";
	public static final String CallHistoryURL = "CallHistoryURL";
	public static final String TransactionHistoryURL = "TransactionHistoryURL";
	public static final String ANI = "ANI";
	public static final String RestrictedFlag = "RestrictedFlag";
	
	public static final String EXCEPTION_START = " | $$$$$$$$$$$$ CAUGHT EXCEPTION ";
	public static final String EXCEPTION_END = " $$$$$$$$$$$$ ";
	
	/** MENU XML **/
	public static final String PROMPTS = "PROMPTS";
	public static final String BARGEIN = "BARGEIN";
	public static final String GRAMMARS = "GRAMMARS";
	public static final String GRAMMAR_TYPE = "GRAMMARTYPES";
	public static final String NEXT_NODE = "NEXTNODE";
	public static final String NEXT_MENU = "NEXTMENU";
	public static final String STATE_ID = "STATEID";
	public static final String MENU_DESC = "MENUDESC";
	public static final String NI_PROMPT = "NIPROMPT";
	public static final String NI_NEXT_NODE = "NINEXTNODE";
	public static final String NM_PROMPT = "NMPROMPT";
	public static final String NM_NEXT_NODE = "NMNEXTNODE";
	public static final String RETRY = "RETRY";
	public static final String MENU_TIMEOUT = "MENU_TIMEOUT";
	public static final String AGENT_ID = "AGENTID";

	
	
	/** CONFIG XML **/
	public static final String INTER_DIGIT_TIMEOUT = "INTERDIGITTIMEOUT";
	public static final String NO_INPUT_TIMEOUT = "NOINPUTTIMEOUT";
	public static final String MAX_TRIES_VALUE = "MAXTRIESVALUE";
	public static final String MAX_NO_INPUT_TRIES = "MAXNOINPUT_TRIES";
	public static final String MAX_NO_MATCH_TRIES = "MAXNOMATCH_TRIES";
	public static final String NO_INPUT_PROMPT = "NOINPUTPROMPT";
	public static final String NO_MATCH_PROMPT = "NOMATCHPROMPT";
	public static final String TRIES_EXCEED_PROMPT = "TRIESEXCEEDPROMPT";
	public static final String RETRY_CUMLATIVE_FLAG = "RETRYCUMLATIVEFLAG";
	public static final String DEFAULT_LANGUAGE = "DEFAULT_LANGUAGE";
	public static final String NEXTNODE = "NEXTNODE";
	public static final String ORIGIN_TIME_ZONE = "ORIGIN_TIME_ZONE";
	public static final String WORKING_HOURS_CHECK = "WORKING_HOURS_CHECK";
	public static final String WORKDAYS = "WORKDAYS";
	public static final String WORKTIME = "WORKTIME";
	public static final String TRANSFER_MESSAGE = "TRANSFER_MESSAGE";
	public static final String TRANSFER_MESSAGE_FLAG = "TRANSFER_MESSAGE_FLAG";
	public static final String CLOSED_MESSAGE = "CLOSED_MESSAGE";
	public static final String END_CALL_ANN = "END_CALL_ANN";
	public static final String TRANSFER_994 = "TRANSFER_994";
	public static final String TRANSFER_VDN = "TRANSFER_VDN";
	public static final String LANGUAGE= "LANGUAGE";
	public static final String LANGUAGECODE= "LANGUAGECODE";
	public static final String Transfer994Agent= "Transfer994Agent";
	public static final String Transfer980InterAgent= "Transfer980InterAgent";
	public static final String Transfer555Agent= "Transfer555Agent";	
	public static final String SKILLNAME= "SkillName";
	
	
	
	/** API XML **/
	
	public static final String END_POINT_URL = "END_POINT_URL";
	public static final String INPUT_HEADERS = "INPUT_HEADERS";
	public static final String INPUT = "INPUT";
	public static final String OUTPUT_HEADERS = "OUTPUT_HEADERS";
	public static final String OUTPUT = "OUTPUT";
	public static final String SUCCESS_MESSAGE = "SUCCESS_MESSAGE";
	public static final String SUCCESS_MESSAGE_NEXTNODE = "SUCCESS_MESSAGE_NEXTNODE";
	public static final String FAILURE_MESSAGE = "FAILURE_MESSAGE";
	public static final String FAILURE_MESSAGE_NEXTNODE = "FAILURE_MESSAGE_NEXTNODE";
	public static final String APIID = "APIID";
	public static final String REQUEST_TYPE = "REQUEST_TYPE";
	public static final String REQUEST_TIMEOUT = "REQUEST_TIMEOUT";
	public static final String MW_RESPONSE_CODENAME = "MW_RESPONSE_CODENAME";
	public static final String MW_SUCCESS_RESPONSECODE = "MW_SUCCESS_RESPONSECODE";
	public static final String API_RESPONSE_CODENAME = "API_RESPONSE_CODENAME";
	public static final String API_SUCCESS_RESPONSECODE = "API_SUCCESS_RESPONSECODE";

	
}
