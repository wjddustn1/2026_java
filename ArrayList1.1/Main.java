# 31905 ArrayList1 - 형성평가1

## Q1. 정수 값을 저장할 수 있는 빈 ArrayList를 만드는 올바른 코드는?

1) ArrayList<int> list = new ArrayList<int>();
2) ArrayList<Integer> list = new ArrayList<Integer>();
3) int[] list = new int[0];
4) ArrayList<Integer> list = new Integer();

**정답: 2번**

**풀이**
- ArrayList에는 int 같은 기본형을 넣을 수 없고, Integer 같은 래퍼 클래스를 써야 한다. → 1번 오답
- 3번은 ArrayList가 아니라 배열이다.
- 4번은 ArrayList 변수에 Integer 객체를 넣으려 해서 타입이 맞지 않는다.

## Q2. 배열 a, 문자열 s, ArrayList list의 길이 또는 크기를 올바르게 구한 것은?

1) a.length(), s.length(), list.length()
2) a.length, s.length, list.size
3) a.length, s.length(), list.size()
4) a.size(), s.size(), list.length

**정답: 3번**

**풀이**
- 배열은 `length` (괄호 없음, 속성)
- 문자열은 `length()` (괄호 있음, 메서드)
- ArrayList는 `size()` (괄호 있음, 메서드)

## Q3. 다음 코드의 출력 결과는?

```java
ArrayList<Integer> list = new ArrayList<Integer>();
System.out.println(list.add(10));
list.add(20);
int old = list.set(0, 30);
System.out.println(old + " " + list.size());
```

1) true / 10 2
2) false / 10 2
3) true / 30 2
4) true / 10 3

**정답: 1번**

**풀이**
- `add()`는 추가에 성공하면 `true`를 반환한다. → 첫 줄 출력은 `true`
- `set(0, 30)`은 0번 값을 30으로 바꾸고, 바뀌기 전 값(10)을 반환한다. → old = 10
- set은 값만 바꾸므로 크기는 그대로 2 → 두 번째 줄 출력은 `10 2`

## Q4. 다음 코드의 출력 결과는?

```java
ArrayList<Integer> list = new ArrayList<Integer>();
list.add(10);
list.add(20);
list.add(30);
list.add(1, 99);
int removed = list.remove(2);
System.out.println(removed + " " + list.get(2));
```

1) 99 30
2) 20 99
3) 30 20
4) 20 30

**정답: 4번**

**풀이**
- add 3번 후: [10, 20, 30]
- `add(1, 99)`: 1번 자리에 끼워 넣고 뒤는 밀린다. → [10, 99, 20, 30]
- `remove(2)`: 2번 자리의 20을 삭제하고 그 값을 반환한다. → removed = 20, 리스트는 [10, 99, 30]
- `get(2)`: 2번 자리 값은 30
- 출력: `20 30`

## Q5. 원소가 3개인 ArrayList<Integer> list가 있다. 다음 호출을 각각 처음 목록에서 독립적으로 실행할 때 정상적으로 수행되는 호출은?

1) list.get(3)
2) list.add(3, 50)
3) list.set(3, 50)
4) list.remove(3)

**정답: 2번**

**풀이**
- 원소가 3개면 인덱스는 0, 1, 2까지만 있다.
- `get(3)`, `set(3, 50)`, `remove(3)`은 없는 3번 자리를 건드려서 IndexOutOfBoundsException이 난다.
- `add(3, 50)`은 맨 끝(크기와 같은 위치)에 추가하는 것이라 허용된다. → [?, ?, ?, 50]