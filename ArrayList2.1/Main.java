# 31916 ArrayList2 - 형성평가1

## Q1. 다음 코드의 출력 결과는?

```java
ArrayList<Integer> a = new ArrayList<Integer>();
a.add(10);
a.add(20);
ArrayList<Integer> b = new ArrayList<Integer>();
for (int value : a) {
    b.add(value);
}
b.set(0, 99);
System.out.println(a.get(0) + " " + b.get(0));
```

1) 99 99
2) 10 99
3) 10 10
4) 99 10

**정답: 2번**

**풀이**
- b는 새로 만든 별개의 리스트이고, for문으로 a의 값을 하나씩 복사해 넣었다.
- 그래서 `b.set(0, 99)`는 b만 바꾸고 a에는 영향이 없다. → a.get(0) = 10, b.get(0) = 99
- 만약 `b = a;`처럼 썼다면 같은 리스트를 가리켜서 둘 다 99가 된다.

## Q2. Box 클래스는 정수를 저장하며, 생성자 Box(int value), 접근자 getValue(), 변경자 setValue(int value)가 있다. 다음 코드의 출력 결과는?

```java
ArrayList<Box> a = new ArrayList<Box>();
a.add(new Box(10));
ArrayList<Box> b = new ArrayList<Box>();
b.add(a.get(0));
b.get(0).setValue(30);
System.out.println(a.get(0).getValue() + " " + b.get(0).getValue());
```

1) 10 30
2) 30 10
3) 30 30
4) 10 10

**정답: 3번**

**풀이**
- `b.add(a.get(0))`은 Box를 새로 만드는 게 아니라 같은 Box 객체의 주소(참조)를 b에 넣는다.
- 그래서 a와 b가 같은 Box 하나를 함께 가리킨다.
- `b.get(0).setValue(30)`으로 그 Box의 값을 바꾸면 a에서 봐도 30이다. → 출력 `30 30`
- Q1과 다른 점: Q1은 set으로 b의 칸에 새 값을 넣은 것이고, Q2는 같은 객체의 내용을 직접 고친 것이다.

## Q3. 다음 코드의 출력 결과는? 각 Integer 원소는 int로 언박싱하여 비교한다.

```java
ArrayList<Integer> list = new ArrayList<Integer>();
list.add(500);
list.add(10);
list.add(500);
boolean found = false;
for (int i = 0; i < list.size(); i++) {
    for (int j = i + 1; j < list.size(); j++) {
        int a = list.get(i);
        int b = list.get(j);
        if (a == b) found = true;
    }
}
System.out.println(found);
```

1) false
2) 500
3) 0
4) true

**정답: 4번**

**풀이**
- 이중 for문으로 서로 다른 두 원소를 모두 비교해서 같은 값이 있는지 찾는 코드다.
- 0번(500)과 2번(500)이 같으므로 found = true
- `int a`, `int b`로 꺼내서 값을 비교하기 때문에 500처럼 큰 수도 정상적으로 같다고 나온다.
- 주의: `list.get(i) == list.get(j)`처럼 Integer끼리 바로 비교하면 -128~127 밖의 수는 false가 나올 수 있다. Integer끼리는 `equals()`를 써야 한다.

## Q4. 다음 코드에서 마지막 목록의 원소를 순서대로 나열한 것은?

```java
ArrayList<Integer> list = new ArrayList<Integer>();
list.add(10);
list.add(20);
list.add(30);
for (int i = 0; i < list.size() / 2; i++) {
    int j = list.size() - 1 - i;
    int temp = list.get(i);
    list.set(i, list.get(j));
    list.set(j, temp);
}
```

1) 30 20 10
2) 20 30 10
3) 10 20 30
4) 10 30 20

**정답: 1번**

**풀이**
- 앞쪽 i번과 뒤쪽 j번을 서로 바꿔서 리스트를 뒤집는 코드다.
- 크기가 3이면 `3 / 2 = 1`이라 i = 0일 때 한 번만 반복한다.
- i = 0, j = 2 → 10과 30을 바꾼다. → [30, 20, 10]

## Q5. 다음 코드에서 마지막 목록의 원소를 순서대로 나열한 것은?

```java
ArrayList<Integer> list = new ArrayList<Integer>();
list.add(10);
list.add(20);
list.add(30);
int last = list.remove(list.size() - 1);
list.add(0, last);
```

1) 20 30 10
2) 30 10 20
3) 30 20 10
4) 10 20 30

**정답: 2번**

**풀이**
- `remove(list.size() - 1)` = `remove(2)`: 마지막 30을 빼고 그 값을 반환한다. → last = 30, 리스트는 [10, 20]
- `add(0, last)`: 맨 앞에 30을 끼워 넣고 나머지는 뒤로 밀린다. → [30, 10, 20]
- 마지막 원소를 맨 앞으로 옮기는(오른쪽으로 한 칸 회전) 코드다.