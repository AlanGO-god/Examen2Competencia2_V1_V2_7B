grammar Expr;
root: expr EOF;

expr: NUM | TEXT;

INIT_TAG: '<?xml' ~[ \r\n]+ '?>';
OPEN_TAG: '<'  ~[ \r\n]+ '>';
CLOSE_TAG: '</'  ~[ \r\n]+ '>';
EMPYTY_TAG: '<'  ~[ \r\n]+ '/>';

NUM: [0-9]+;
TEXT: [a-zA-Z]+;

WS: [ \t\r\n]+ -> skip;