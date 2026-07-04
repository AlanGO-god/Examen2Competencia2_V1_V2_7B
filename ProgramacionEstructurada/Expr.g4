grammar Expr ;

root: expr EOF ;

expr: EOF;

IMPORT: 'import';
JAVA: 'java';
UTILS: 'utils';
SCANNER: 'Scanner';
MAIN: 'main';
PUBLIC: 'public';
CLASS: 'class';
STATIC: 'static';
VOID: 'void';
STRING: 'String';
PRINT: 'System.out.println';
INT: 'int';
DOUBLE: 'double';
BOOL: 'boolean';
ARRAY: '[]';
GET: 'get';
SET: 'set';
FOR: 'for';
WHILE: 'while';
DO: 'do';
IF: 'if';
ELSE: 'else';
SWITCH: 'switch';
CASE: 'case';

ID: [_$a-zA-Z][a-zA-Z]+;
NUM: [0-9]+;

PUNTO: '.';
COMA: ',';
COLON: ':';
SEMICOLON: ';';
PAREN_IZQ: '(';
PAREN_DER: ')';
LLA_IZQ: '{';
LLA_DER: '}';
COR_IZQ: '[';
COR_DER: ']';
ASIGN: '=';
MAS: '+';
MENOS: '-';
MULT: '*';
DIV: '/';
MOD: '%';
COMILLAS: '"';

OP_MAYOR: '>';
OP_MENOR: '<';
OP_MAY_EQ: '>=';
OP_MEN_EQ: '<=';
OP_NEG: '!';
OP_NEG_EQ: '!=';
OP_IGUALDAD: '==';
OP_OR: '||';
OP_AND: '&&';
TRUE: 'true';
FALSE: 'false';

CADENA: '"' ~["\r\n]+ '"';

WS: [ \t\r\n]+ -> skip;