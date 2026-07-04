# Generated from ./Expr.g4 by ANTLR 4.13.2
# encoding: utf-8
from antlr4 import *
from io import StringIO
import sys
if sys.version_info[1] > 5:
	from typing import TextIO
else:
	from typing.io import TextIO

def serializedATN():
    return [
        4,1,56,10,2,0,7,0,2,1,7,1,1,0,1,0,1,0,1,1,1,1,1,1,0,0,2,0,2,0,0,
        7,0,4,1,0,0,0,2,7,1,0,0,0,4,5,3,2,1,0,5,6,5,0,0,1,6,1,1,0,0,0,7,
        8,5,0,0,1,8,3,1,0,0,0,0
    ]

class ExprParser ( Parser ):

    grammarFileName = "Expr.g4"

    atn = ATNDeserializer().deserialize(serializedATN())

    decisionsToDFA = [ DFA(ds, i) for i, ds in enumerate(atn.decisionToState) ]

    sharedContextCache = PredictionContextCache()

    literalNames = [ "<INVALID>", "'import'", "'java'", "'utils'", "'Scanner'", 
                     "'main'", "'public'", "'class'", "'static'", "'void'", 
                     "'String'", "'System.out.println'", "'int'", "'double'", 
                     "'boolean'", "'[]'", "'get'", "'set'", "'for'", "'while'", 
                     "'do'", "'if'", "'else'", "'switch'", "'case'", "<INVALID>", 
                     "<INVALID>", "'.'", "','", "':'", "';'", "'('", "')'", 
                     "'{'", "'}'", "'['", "']'", "'='", "'+'", "'-'", "'*'", 
                     "'/'", "'%'", "'\"'", "'>'", "'<'", "'>='", "'<='", 
                     "'!'", "'!='", "'=='", "'||'", "'&&'", "'true'", "'false'" ]

    symbolicNames = [ "<INVALID>", "IMPORT", "JAVA", "UTILS", "SCANNER", 
                      "MAIN", "PUBLIC", "CLASS", "STATIC", "VOID", "STRING", 
                      "PRINT", "INT", "DOUBLE", "BOOL", "ARRAY", "GET", 
                      "SET", "FOR", "WHILE", "DO", "IF", "ELSE", "SWITCH", 
                      "CASE", "ID", "NUM", "PUNTO", "COMA", "COLON", "SEMICOLON", 
                      "PAREN_IZQ", "PAREN_DER", "LLA_IZQ", "LLA_DER", "COR_IZQ", 
                      "COR_DER", "ASIGN", "MAS", "MENOS", "MULT", "DIV", 
                      "MOD", "COMILLAS", "OP_MAYOR", "OP_MENOR", "OP_MAY_EQ", 
                      "OP_MEN_EQ", "OP_NEG", "OP_NEG_EQ", "OP_IGUALDAD", 
                      "OP_OR", "OP_AND", "TRUE", "FALSE", "CADENA", "WS" ]

    RULE_root = 0
    RULE_expr = 1

    ruleNames =  [ "root", "expr" ]

    EOF = Token.EOF
    IMPORT=1
    JAVA=2
    UTILS=3
    SCANNER=4
    MAIN=5
    PUBLIC=6
    CLASS=7
    STATIC=8
    VOID=9
    STRING=10
    PRINT=11
    INT=12
    DOUBLE=13
    BOOL=14
    ARRAY=15
    GET=16
    SET=17
    FOR=18
    WHILE=19
    DO=20
    IF=21
    ELSE=22
    SWITCH=23
    CASE=24
    ID=25
    NUM=26
    PUNTO=27
    COMA=28
    COLON=29
    SEMICOLON=30
    PAREN_IZQ=31
    PAREN_DER=32
    LLA_IZQ=33
    LLA_DER=34
    COR_IZQ=35
    COR_DER=36
    ASIGN=37
    MAS=38
    MENOS=39
    MULT=40
    DIV=41
    MOD=42
    COMILLAS=43
    OP_MAYOR=44
    OP_MENOR=45
    OP_MAY_EQ=46
    OP_MEN_EQ=47
    OP_NEG=48
    OP_NEG_EQ=49
    OP_IGUALDAD=50
    OP_OR=51
    OP_AND=52
    TRUE=53
    FALSE=54
    CADENA=55
    WS=56

    def __init__(self, input:TokenStream, output:TextIO = sys.stdout):
        super().__init__(input, output)
        self.checkVersion("4.13.2")
        self._interp = ParserATNSimulator(self, self.atn, self.decisionsToDFA, self.sharedContextCache)
        self._predicates = None




    class RootContext(ParserRuleContext):
        __slots__ = 'parser'

        def __init__(self, parser, parent:ParserRuleContext=None, invokingState:int=-1):
            super().__init__(parent, invokingState)
            self.parser = parser

        def expr(self):
            return self.getTypedRuleContext(ExprParser.ExprContext,0)


        def EOF(self):
            return self.getToken(ExprParser.EOF, 0)

        def getRuleIndex(self):
            return ExprParser.RULE_root




    def root(self):

        localctx = ExprParser.RootContext(self, self._ctx, self.state)
        self.enterRule(localctx, 0, self.RULE_root)
        try:
            self.enterOuterAlt(localctx, 1)
            self.state = 4
            self.expr()
            self.state = 5
            self.match(ExprParser.EOF)
        except RecognitionException as re:
            localctx.exception = re
            self._errHandler.reportError(self, re)
            self._errHandler.recover(self, re)
        finally:
            self.exitRule()
        return localctx


    class ExprContext(ParserRuleContext):
        __slots__ = 'parser'

        def __init__(self, parser, parent:ParserRuleContext=None, invokingState:int=-1):
            super().__init__(parent, invokingState)
            self.parser = parser

        def EOF(self):
            return self.getToken(ExprParser.EOF, 0)

        def getRuleIndex(self):
            return ExprParser.RULE_expr




    def expr(self):

        localctx = ExprParser.ExprContext(self, self._ctx, self.state)
        self.enterRule(localctx, 2, self.RULE_expr)
        try:
            self.enterOuterAlt(localctx, 1)
            self.state = 7
            self.match(ExprParser.EOF)
        except RecognitionException as re:
            localctx.exception = re
            self._errHandler.reportError(self, re)
            self._errHandler.recover(self, re)
        finally:
            self.exitRule()
        return localctx





