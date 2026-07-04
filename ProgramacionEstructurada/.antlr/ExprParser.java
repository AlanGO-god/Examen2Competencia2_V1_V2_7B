// Generated from c:/Users/lugor/OneDrive/Documentos/Examen2doParcial/Examen_Segundo_Parcial_Automatas_2/ProgramacionEstructurada/Expr.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class ExprParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IMPORT=1, JAVA=2, UTILS=3, SCANNER=4, MAIN=5, PUBLIC=6, CLASS=7, STATIC=8, 
		VOID=9, STRING=10, PRINT=11, INT=12, DOUBLE=13, BOOL=14, ARRAY=15, GET=16, 
		SET=17, FOR=18, WHILE=19, DO=20, IF=21, ELSE=22, SWITCH=23, CASE=24, ID=25, 
		NUM=26, PUNTO=27, COMA=28, COLON=29, SEMICOLON=30, PAREN_IZQ=31, PAREN_DER=32, 
		LLA_IZQ=33, LLA_DER=34, COR_IZQ=35, COR_DER=36, ASIGN=37, MAS=38, MENOS=39, 
		MULT=40, DIV=41, MOD=42, COMILLAS=43, OP_MAYOR=44, OP_MENOR=45, OP_MAY_EQ=46, 
		OP_MEN_EQ=47, OP_NEG=48, OP_NEG_EQ=49, OP_IGUALDAD=50, OP_OR=51, OP_AND=52, 
		TRUE=53, FALSE=54, CADENA=55, WS=56;
	public static final int
		RULE_root = 0, RULE_expr = 1;
	private static String[] makeRuleNames() {
		return new String[] {
			"root", "expr"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'import'", "'java'", "'utils'", "'Scanner'", "'main'", "'public'", 
			"'class'", "'static'", "'void'", "'String'", "'System.out.println'", 
			"'int'", "'double'", "'boolean'", "'[]'", "'get'", "'set'", "'for'", 
			"'while'", "'do'", "'if'", "'else'", "'switch'", "'case'", null, null, 
			"'.'", "','", "':'", "';'", "'('", "')'", "'{'", "'}'", "'['", "']'", 
			"'='", "'+'", "'-'", "'*'", "'/'", "'%'", "'\"'", "'>'", "'<'", "'>='", 
			"'<='", "'!'", "'!='", "'=='", "'||'", "'&&'", "'true'", "'false'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IMPORT", "JAVA", "UTILS", "SCANNER", "MAIN", "PUBLIC", "CLASS", 
			"STATIC", "VOID", "STRING", "PRINT", "INT", "DOUBLE", "BOOL", "ARRAY", 
			"GET", "SET", "FOR", "WHILE", "DO", "IF", "ELSE", "SWITCH", "CASE", "ID", 
			"NUM", "PUNTO", "COMA", "COLON", "SEMICOLON", "PAREN_IZQ", "PAREN_DER", 
			"LLA_IZQ", "LLA_DER", "COR_IZQ", "COR_DER", "ASIGN", "MAS", "MENOS", 
			"MULT", "DIV", "MOD", "COMILLAS", "OP_MAYOR", "OP_MENOR", "OP_MAY_EQ", 
			"OP_MEN_EQ", "OP_NEG", "OP_NEG_EQ", "OP_IGUALDAD", "OP_OR", "OP_AND", 
			"TRUE", "FALSE", "CADENA", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Expr.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public ExprParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RootContext extends ParserRuleContext {
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode EOF() { return getToken(ExprParser.EOF, 0); }
		public RootContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_root; }
	}

	public final RootContext root() throws RecognitionException {
		RootContext _localctx = new RootContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_root);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(4);
			expr();
			setState(5);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(ExprParser.EOF, 0); }
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
	}

	public final ExprContext expr() throws RecognitionException {
		ExprContext _localctx = new ExprContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_expr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(7);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u00018\n\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000"+
		"\u0000\u0002\u0000\u0002\u0000\u0000\u0007\u0000\u0004\u0001\u0000\u0000"+
		"\u0000\u0002\u0007\u0001\u0000\u0000\u0000\u0004\u0005\u0003\u0002\u0001"+
		"\u0000\u0005\u0006\u0005\u0000\u0000\u0001\u0006\u0001\u0001\u0000\u0000"+
		"\u0000\u0007\b\u0005\u0000\u0000\u0001\b\u0003\u0001\u0000\u0000\u0000"+
		"\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}