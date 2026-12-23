
class MinStack:

    def __init__(self):
        self.stack = []
        self.minStack = []
        #store pq with 
        # [1,2,3,4]. 1st inserted, 2nd inserted, 3rd inserted, 4th inserted
        #end is the most recently inserted value

    def push(self, val: int) -> None:
        self.stack.append(val) #insert at the end
        if(len(self.minStack) > 0):
            if(self.minStack[-1] > val):
                self.minStack.append(val);
            else:
                self.minStack.append(self.minStack[-1])
        else:
            #0 cur elements in the stack
            self.minStack.append(val)
        

        

    def pop(self) -> None:
        if(len(self.stack) >= 1):
            self.stack.pop();
            self.minStack.pop()
        
        

    def top(self) -> int:
        return self.stack[-1]

    def getMin(self) -> int:
        return self.minStack[-1]
        #naive: bottom [-1,-6,-2,-7] top - loop thru and return lowest number O(n) time

        #keep track of minimums but if top element is popped, need the previous min element
        
